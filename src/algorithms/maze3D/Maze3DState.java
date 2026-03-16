package algorithms.maze3D;

import algorithms.search.AState;

import java.io.Serializable;

// Represents a state in a 3D maze
public class Maze3DState extends AState implements Serializable {

    private int depth;
    private int row;
    private int col;
    private int content;

    public Maze3DState(AState parent, double cost, int depth, int row, int col, int content) {
        super(parent, cost);
        this.depth = depth;
        this.row = row;
        this.col = col;
        this.content = content;
    }

    public int getDepth() {
        return depth;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public int getContent() {
        return content;
    }

    @Override
    public String toString() {
        return "{" + depth  + ", " + row + ", " + col + "}";
    }

    @Override
    public int hashCode() {
        return depth * 10000 + row * 100 + col;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Maze3DState)) return false;
        Maze3DState other = (Maze3DState) obj;
        return this.depth == other.depth && this.row == other.row && this.col == other.col;
    }
}
