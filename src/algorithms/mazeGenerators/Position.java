package algorithms.mazeGenerators;

import java.io.Serializable;
import java.util.Comparator;

public class Position implements Comparable, Serializable{
    private int row;
    private int col;
    private Position parent;
    public Position() {
        row = 0;
        col = 0;
        parent = null;
    }
    public Position(int row, int col, Position parent) {
        this.row = row;
        this.col = col;
        this.parent = parent;
    }

    public int getRow() {
        return row;
    }
    public int getCol() {
        return col;
    }
    public Position getParent() {
        return parent;
    }
    public int getRowIndex() {
        return row;
    }
    public int getColumnIndex() {
        return col;
    }

    /*   Setters   */
    public void setRow(int row) {
        this.row = row;
    }
    public void setCol(int col) {
        this.col = col;
    }
    public void setParent(Position parent) {
        this.parent = parent;
    }
    public void print() {
        System.out.print(this);
    }

    public Position checkPosition() {
        int resRow = this.row - parent.row;
        int resCol = this.col - parent.col;

        if(resRow != 0) {
            return new Position(this.row + resRow, this.col, this);
        }
        if(resCol != 0) {
            return new Position(this.row, this.col + resCol, this);
        }
        return null;

    }

    @Override
    public int compareTo(Object o) {
        if((this.row == ((Position)o).row) &&(this.col ==((Position)o).col) )
            return 0;
        return 1;
    }

    @Override
    public String toString() {
        return "{" + row + "," + col + "}";
    }
}

