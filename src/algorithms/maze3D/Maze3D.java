package algorithms.maze3D;

import java.io.Serializable;

public class Maze3D implements Serializable {
    private Position3D start;
    private Position3D goal;
    private int[][][] mazeMat;
    private int depth;
    private int rows;
    private int cols;

    public Maze3D() {
        this.depth = 5;
        this.rows = 5;
        this.cols = 5;
        mazeMat = new int[depth][rows][cols];
    }

    public Maze3D(int depth, int rows, int cols) {
        this.depth = depth;
        this.rows = rows;
        this.cols = cols;
        mazeMat = new int[depth][rows][cols];
    }

    public Position3D getStartPosition() {
        return start;
    }

    public Position3D getGoalPosition() {
        return goal;
    }

    public int[][][] getMap() {
        return mazeMat;
    }

    public int getValue(int d, int r, int c) {
        return mazeMat[d][r][c];
    }

    public void setValue(int d, int r, int c, int value) {
        mazeMat[d][r][c] = value;
    }

    public int getDepthIndex() {
        return depth;
    }

    public int getRowIndex() {
        return rows;
    }

    public int getColumnIndex() {
        return cols;
    }

    public void setMazeArray(int[][][] mazeArray) {
        this.mazeMat = mazeArray;
    }

    public void setStart(Position3D start) {
        this.start = start;
    }

    public void setGoal(Position3D goal) {
        this.goal = goal;
    }

    public void print() {
        for (int d = 0; d < depth; d++) {
            System.out.println("Layer " + d + ":");
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    if (d == start.getDepthIndex() && r == start.getRowIndex() && c == start.getColumnIndex())
                        System.out.print('S');
                    else if (d == goal.getDepthIndex() && r == goal.getRowIndex() && c == goal.getColumnIndex())
                        System.out.print('E');
                    else {
                        if (mazeMat[d][r][c] == 0) {
                            System.out.print(' ');
                        } else {
                            System.out.print('X');
                        }
                    }
                }
                System.out.println();
            }
            System.out.println();
        }
    }
}
