package algorithms.search;

import algorithms.mazeGenerators.Maze;
import java.util.ArrayList;
import java.util.HashSet;

// Adapts a Maze object into a searchable domain
public class SearchableMaze implements ISearchable {

    private Maze searchMaze;                  // The maze to be searched
    private HashSet<MazeState> statePool;     // Set of all evaluated states

    // Constructor initializes with a given Maze
    public SearchableMaze(Maze maze) {
        statePool = new HashSet<>();
        searchMaze = maze;
    }

    // Returns the internal pool of evaluated states
    public HashSet<MazeState> getStatePool() {
        return statePool;
    }

    // Clears the state pool
    @Override
    public void clear() {
        statePool.clear();
    }

    // Returns the starting state of the maze
    @Override
    public AState getStartState() {
        int row = searchMaze.getStartPosition().getRowIndex();
        int col = searchMaze.getStartPosition().getColumnIndex();
        int content = searchMaze.getMazeMat()[row][col];
        return new MazeState(null, 0, row, col, content);
    }

    // Returns the goal state of the maze
    @Override
    public AState getGoalState() {
        int row = searchMaze.getGoalPosition().getRowIndex();
        int col = searchMaze.getGoalPosition().getColumnIndex();
        int content = searchMaze.getMazeMat()[row][col];
        AState target = new MazeState(null, 0, row, col, content);

        if (statePool.contains(target)) {
            for (AState state : statePool) {
                if (state.equals(target)) {
                    return state;
                }
            }
        }
        return target;
    }

    // Returns a unique state if already exists in the pool; otherwise creates and adds it
    private AState checkIfExists(AState current, double cost, int x, int y, int content) {
        AState newState = new MazeState(current, cost, x, y, content);
        if (statePool.contains(newState)) {
            for (AState state : statePool) {
                if (state.equals(newState)) {
                    if (cost < state.getCost()) {
                        state.setParent(current);
                        state.setCost(cost);
                    }
                    return state;
                }
            }
        } else {
            statePool.add((MazeState) newState);
        }
        return newState;
    }

    // Returns all possible states accessible from a given state
    @Override
    public ArrayList<AState> getAllPossibleStates(AState curr) {
        MazeState current = (MazeState) curr;
        int currX = current.getX();
        int currY = current.getY();
        ArrayList<AState> allPossibleStates = new ArrayList<>();

        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if ((currX + i < searchMaze.getNumOfRows()) && (currX + i >= 0) &&
                        (currY + j < searchMaze.getNumOfCols()) && (currY + j >= 0)) {

                    if (i == 0 && j == 0)
                        continue;

                    int content = searchMaze.getMazeMat()[currX + i][currY + j];

                    // Diagonal move: check at least one side path
                    if (i != 0 && j != 0) {
                        if (content == 0) {
                            int side1 = searchMaze.getMazeMat()[currX][currY + j];
                            int side2 = searchMaze.getMazeMat()[currX + i][currY];
                            if (side1 == 0 || side2 == 0) {
                                AState neighbor = checkIfExists(current, current.getCost() + 1.5, currX + i, currY + j, content);
                                allPossibleStates.add(neighbor);
                            }
                        }
                    } else {
                        // Vertical or horizontal
                        if (content == 0) {
                            AState neighbor = checkIfExists(current, current.getCost() + 1, currX + i, currY + j, content);
                            allPossibleStates.add(neighbor);
                        }
                    }
                }
            }
        }
        return allPossibleStates;
    }
}
