package algorithms.maze3D;

import java.util.ArrayList;
import java.util.Random;

public class MyMaze3DGenerator extends  AMaze3DGenerator{
    @Override
    public Maze3D generate(int depth, int rows, int cols) {
        Maze3D maze = new Maze3D(depth, rows, cols);
        Random rand = new Random();
        // Fill maze with walls (1)
        for (int d = 0; d < depth; d++) {
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    maze.setValue(d, r, c, 1);
                }
            }
        }
        // Choose a random starting position
        Position3D start = new Position3D(0, rand.nextInt(rows), rand.nextInt(cols));
        maze.setValue(start.getDepthIndex(), start.getRowIndex(), start.getColumnIndex(), 0);
        maze.setStart(start);
        ArrayList<Position3D> neighbors = new ArrayList<>();
        // Add valid neighbors (6 directions in 3D)
        int[][] directions = {
                {1, 0, 0}, {-1, 0, 0}, // depth
                {0, 1, 0}, {0, -1, 0}, // row
                {0, 0, 1}, {0, 0, -1}  // col
        };
        for (int[] dir : directions) {
            try{
                int nd = start.getDepthIndex() + dir[0];
                int nr = start.getRowIndex() + dir[1];
                int nc = start.getColumnIndex() + dir[2];
                if (nd >= 0 && nd < depth && nr >= 0 && nr < rows && nc >= 0 && nc < cols) {
                    neighbors.add(new Position3D(nd, nr, nc, start));
                }
            }catch (Exception e){
                continue;
            }
        }
        Position3D goal = null;
        while (!neighbors.isEmpty()) {
            Position3D chosen = neighbors.remove((int) rand.nextInt(neighbors.size()));
            Position3D opposite = chosen.checkPosition();
            try {
                // If both current and opposite cells are walls
                if (maze.getValue(chosen.getDepthIndex(), chosen.getRowIndex(), chosen.getColumnIndex()) == 1) {
                    if (maze.getValue(opposite.getDepthIndex(), opposite.getRowIndex(), opposite.getColumnIndex()) == 1) {
                        // Carve a path through them
                        maze.setValue(chosen.getDepthIndex(), chosen.getRowIndex(), chosen.getColumnIndex(), 0);
                        maze.setValue(opposite.getDepthIndex(), opposite.getRowIndex(), opposite.getColumnIndex(), 0);
                        goal = opposite;
                        // Add new neighbors of the opposite cell to the list
                        for (int[] dir : directions) {
                            int nd = opposite.getDepthIndex() + dir[0];
                            int nr = opposite.getRowIndex() + dir[1];
                            int nc = opposite.getColumnIndex() + dir[2];
                            if (nd >= 0 && nd < depth && nr >= 0 && nr < rows && nc >= 0 && nc < cols &&
                                    maze.getValue(nd, nr, nc) == 1) {
                                neighbors.add(new Position3D(nd, nr, nc, opposite));
                            }
                        }
                    }
                }
            }catch (Exception e){
                // ignore errors
                continue;
            }
            // Once no more neighbors, set the goal
            if (neighbors.isEmpty()) {
                assert goal != null;
                maze.setValue(goal.getDepthIndex(), goal.getRowIndex(), goal.getColumnIndex(), 0);
                maze.setGoal(goal);
            }
        }
        return maze;
    }
}



