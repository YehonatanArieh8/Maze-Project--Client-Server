package algorithms.mazeGenerators;
import java.util.ArrayList;

public class SimpleMazeGenerator extends AMazeGenerator {
    public Maze generate(int rows, int cols) {
        maze = new Maze(rows, cols);
        //initiate the maze with walls
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                maze.setMaze(i, j, 1);
            }
        }
        //initiallize start position
        Position start = new Position((int) ((Math.random()) * rows), 0, null);
        maze.setMaze(start.getRowIndex(), start.getColumnIndex(), 0);
        maze.setStart(start);
        //initiallize goal position
        Position goal = new Position((int) ((Math.random()) * rows), cols-1, null);
        maze.setMaze(goal.getRowIndex(), goal.getColumnIndex(), 0);
        maze.setGoal(goal);
        //start
        Position temp = start;
        while (temp.compareTo(goal) != 0) {
            //while didn't finish maze swich one of the current neighbors of the curr to a path.
            ArrayList<Position> neighbors = new ArrayList<>();
            try {
                for (int i = -1; i <= 1; i++) {
                    for (int j = -1; j <= 1; j++) {
                        if ((i == 0 && j == 0) || (i != 0 && j != 0))
                            continue;
                        int newRow = temp.getRowIndex() + i;
                        int newCol = temp.getColumnIndex() + j;
                        //che if the neighbor isn't out of maze's bounds
                        if (newRow >= 0 && newRow < rows && newCol >= 0 && newCol < cols) {
                            //add possible neighbors to array list
                            neighbors.add(new Position(newRow, newCol, temp));
                        }
                    }
                }
                Position randomNeighbor = neighbors.remove((int) (Math.random() * neighbors.size()));
                maze.setMaze(randomNeighbor.getRowIndex(), randomNeighbor.getColumnIndex(), 0);
                temp = randomNeighbor;
            }catch(Exception e) {
                continue;
            }
        }
        return maze;
    }
}

