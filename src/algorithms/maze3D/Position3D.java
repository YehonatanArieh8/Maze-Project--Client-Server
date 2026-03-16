package algorithms.maze3D;

import java.io.Serializable;

public class Position3D implements Comparable, Serializable {
    private int depth;
    private int row;
    private int col;
    private Position3D parent;

    public Position3D() {
        this.depth = 0;
        this.row = 0;
        this.col = 0;
        this.parent = null;
    }

    public Position3D(int depth, int row, int col, Position3D parent) {
        this.depth = depth;
        this.row = row;
        this.col = col;
        this.parent = parent;
    }

    public Position3D(int depth, int row, int col) {
        this(depth, row, col, null);
    }

    public int getDepthIndex() {
        return depth;
    }

    public int getRowIndex() {
        return row;
    }

    public int getColumnIndex() {
        return col;
    }

    public Position3D getParent() {
        return parent;
    }

    public void setDepth(int depth) {
        this.depth = depth;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public void setCol(int col) {
        this.col = col;
    }

    public void setParent(Position3D parent) {
        this.parent = parent;
    }

    public Position3D checkPosition() {
        if (parent == null) return null;
        int resD = this.depth - parent.depth;
        int resR = this.row - parent.row;
        int resC = this.col - parent.col;

        return new Position3D(this.depth + resD, this.row + resR, this.col + resC, this);
    }

    @Override
    public int compareTo(Object o) {
        Position3D other = (Position3D) o;
        return (this.depth == other.depth && this.row == other.row && this.col == other.col) ? 0 : 1;
    }

    @Override
    public String toString() {
        return "{" + depth + "," + row + "," + col + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Position3D)) return false;
        Position3D other = (Position3D) o;
        return this.depth == other.depth && this.row == other.row && this.col == other.col;
    }

    @Override
    public int hashCode() {
        return depth * 10000 + row * 100 + col;
    }
}
