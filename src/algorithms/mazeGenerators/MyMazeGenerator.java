package algorithms.mazeGenerators;

import java.util.ArrayList;

public class MyMazeGenerator extends AMazeGenerator {
    //Prim algorithm
    @Override
    public Maze generate(int rows, int cols) {
        Maze maze = new Maze(rows, cols);
        // Fill the maze with walls (1)
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                maze.setMaze(i, j, 1);
            }
        }
        // Choose a random starting position
        Position start = new Position(0, (int) ((Math.random()) * cols), null);
        maze.setMaze(start.getRowIndex(), start.getColumnIndex(), 0); // Mark start as path (0)
        maze.setStart(start);
        ArrayList<Position> Neighbors = new ArrayList<>();
        // Add valid neighbors of the start position (up, down, left, right) to the list
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if ((i == 0 && j == 0) || (i != 0 && j != 0))
                    continue; // skip the current position and diagonals
                try {
                    if (maze.getMazeMat()[start.getRowIndex() + i][start.getColumnIndex() + j] == 0)
                        continue; // skip if already path
                } catch (Exception e) {
                    continue; // skip if out of bounds
                }
                Neighbors.add(new Position(start.getRowIndex() + i, start.getColumnIndex() + j, start));
            }
        }
        Position goal = null;
        // While there are unexplored neighbors
        while (!Neighbors.isEmpty()) {
            // Choose a random neighbor from the list
            Position theChosenOne = Neighbors.remove((int) (Math.random() * Neighbors.size()));
            Position Opposite = theChosenOne.checkPosition(); // get the cell beyond the chosen one
            try {
                // If both current and opposite cells are walls
                if (maze.getMazeMat()[theChosenOne.getRowIndex()][theChosenOne.getColumnIndex()] == 1) {
                    if (maze.getMazeMat()[Opposite.getRowIndex()][Opposite.getColumnIndex()] == 1) {
                        // Carve a path through them
                        maze.setMaze(theChosenOne.getRowIndex(), theChosenOne.getColumnIndex(), 0);
                        maze.setMaze(Opposite.getRowIndex(), Opposite.getColumnIndex(), 0);
                        goal = Opposite;

                        // Add new neighbors of the opposite cell to the list
                        for (int i = -1; i <= 1; i++) {
                            for (int j = -1; j <= 1; j++) {
                                if ((i == 0 && j == 0) || (i != 0 && j != 0))
                                    continue;
                                try {
                                    if (maze.getMazeMat()[Opposite.getRowIndex() + i][Opposite.getColumnIndex() + j] == 0)
                                        continue;
                                } catch (Exception e) {
                                    continue;
                                }
                                Neighbors.add(new Position(Opposite.getRowIndex() + i, Opposite.getColumnIndex() + j, Opposite));
                            }
                        }
                    }
                }
            } catch (Exception e) {
                // ignore errors (e.g., index out of bounds)
            }
            // Once no more neighbors, set the goal
            if (Neighbors.isEmpty()) {
                assert goal != null;
                maze.setMaze(goal.getRowIndex(), goal.getColumnIndex(), 0);
                maze.setGoal(goal);
            }
        }
        return maze;
    }
}
