package algorithms.maze3D;


import algorithms.search.AState;
import algorithms.search.ISearchable;

import java.util.ArrayList;
import java.util.HashSet;

public class SearchableMaze3D implements ISearchable {

    private Maze3D maze;
    private HashSet<Maze3DState> statePool;

    public SearchableMaze3D(Maze3D maze) {
        this.maze = maze;
        this.statePool = new HashSet<>();
    }

    @Override
    public void clear() {
        statePool.clear();
    }

    @Override
    public AState getStartState() {
        Position3D pos = maze.getStartPosition();
        int content = maze.getValue(pos.getDepthIndex(), pos.getRowIndex(), pos.getColumnIndex());
        return new Maze3DState(null, 0, pos.getDepthIndex(), pos.getRowIndex(), pos.getColumnIndex(), content);
    }

    @Override
    public AState getGoalState() {
        Position3D pos = maze.getGoalPosition();
        int content = maze.getValue(pos.getDepthIndex(), pos.getRowIndex(), pos.getColumnIndex());
        AState target = new Maze3DState(null, 0, pos.getDepthIndex(), pos.getRowIndex(), pos.getColumnIndex(), content);

        if (statePool.contains(target)) {
            for (AState state : statePool) {
                if (state.equals(target)) return state;
            }
        }
        return target;
    }

    private AState checkIfExists(AState current, double cost, int d, int r, int c, int content) {
        Maze3DState candidate = new Maze3DState(current, cost, d, r, c, content);
        if (statePool.contains(candidate)) {
            for (Maze3DState state : statePool) {
                if (state.equals(candidate)) {
                    if (cost < state.getCost()) {
                        state.setCost(cost);
                        state.setParent(current);
                    }
                    return state;
                }
            }
        } else {
            statePool.add(candidate);
        }
        return candidate;
    }

    @Override
    public ArrayList<AState> getAllPossibleStates(AState curr) {
        Maze3DState current = (Maze3DState) curr;
        int d = current.getDepth();
        int r = current.getRow();
        int c = current.getCol();
        ArrayList<AState> neighbors = new ArrayList<>();

        int[][] directions = {
                {1, 0, 0}, {-1, 0, 0},  // depth
                {0, 1, 0}, {0, -1, 0},  // row
                {0, 0, 1}, {0, 0, -1},  // col
        };

        for (int[] dir : directions) {
            int nd = d + dir[0];
            int nr = r + dir[1];
            int nc = c + dir[2];

            if (nd >= 0 && nd < maze.getDepthIndex() &&
                    nr >= 0 && nr < maze.getRowIndex() &&
                    nc >= 0 && nc < maze.getColumnIndex()) {

                int content = maze.getValue(nd, nr, nc);
                if (content == 0) {
                    double moveCost = (Math.abs(dir[0]) + Math.abs(dir[1]) + Math.abs(dir[2]) == 1) ? 1 : 1.5;
                    AState neighbor = checkIfExists(current, current.getCost() + moveCost, nd, nr, nc, content);
                    neighbors.add(neighbor);
                }
            }
        }
        return neighbors;
    }
}
