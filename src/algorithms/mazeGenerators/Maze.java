package algorithms.mazeGenerators;
import java.io.Serializable;

public class Maze implements Serializable{
    private Position start;
    private Position goal;
    private int [][] mazeMat;
    private int numOfCols;
    private int numOfRows;
    private byte []byteMaze;
    public Maze()  {
        numOfCols = 10;
        numOfRows = 10;
        mazeMat = new int[numOfRows][numOfCols];
    }
    public Maze(int rows, int cols) {
        numOfCols = cols;
        numOfRows = rows;
        mazeMat = new int[rows][cols];
    }

    public Maze(byte []byteArr){

        this.byteMaze = byteArr;
        numOfRows = byteArr[0]& (0xff);
        numOfCols = byteArr[1]& (0xff);
        Position s = new Position(0,0, null);
        Position g = new Position(0,0, null);
        start = s;
        goal = g;
        start.setRow(byteArr[2]& (0xff));
        start.setCol(byteArr[3]& (0xff));
        goal.setRow(byteArr[4]& (0xff));
        goal.setCol(byteArr[5]& (0xff));

        this.mazeMat = new int[numOfRows][numOfCols];
        int counter = 6;
        for ( int i = 0; i < numOfRows; i++) {
            for (int j = 0; j < numOfCols; j++){
                mazeMat[i][j] = byteArr[counter]& (0xff);
                counter++;
            }
        }

    }

    public Position getStart() {
        return start;
    }
    public Position getGoal() {
        return goal;
    }
    public int getNumOfCols() {
        return numOfCols;
    }
    public int getNumOfRows() {
        return numOfRows;
    }
    public int[][] getMazeMat() {
        return mazeMat;
    }
    public Position getStartPosition() {
        return start;
    }
    public Position getGoalPosition() {
        return goal;
    }
    public int getMazePosValue(int row, int col) {
        return mazeMat[row][col];
    }

    public void setMazeArray(int[][] mazeArray) {
        this.mazeMat = mazeArray;
    }
    public void setNumOfCols(int numOfCols) {
        this.numOfCols = numOfCols;
    }

    public void setNumOfRows(int numOfRows) {
        this.numOfRows = numOfRows;
    }
    public void setMaze(int i, int j, int content) {
        mazeMat[i][j] = content;
    }
    public void setStart(Position start) {
        this.start = start;
    }
    public void setGoal(Position goal) {
        this.goal = goal;
    }
    public void print(){
        for(int i = 0; i < numOfRows; i++) {
            for (int j = 0; j < numOfCols; j++) {
                if (i == start.getRowIndex() && j == start.getColumnIndex())
                    System.out.print('S');
                else if (i == goal.getRowIndex() && j == goal.getColumnIndex())
                    System.out.print('E');
                else{
                    if (mazeMat[i][j] == 0) {
                        System.out.print(' ');
                    }
                    if (mazeMat[i][j] == 1) {
                        System.out.print('X');
                    }
                }
            }
            if(i < numOfRows-1)
                System.out.println();
        }
    }

    public byte[] toByteArray(){
        byte []byteArr = new byte[(numOfRows*numOfCols)+6];
        byteArr[0] = ((Integer)numOfRows).byteValue();
        byteArr[1] = ((Integer)numOfCols).byteValue();
        byteArr[2] = ((Integer)getStartPosition().getRowIndex()).byteValue();
        byteArr[3] = ((Integer)getStartPosition().getColumnIndex()).byteValue();
        byteArr[4] = ((Integer)getGoalPosition().getRowIndex()).byteValue();
        byteArr[5] = ((Integer)getGoalPosition().getColumnIndex()).byteValue();
        int counter = 6;

        for ( int i = 0; i < numOfRows; i++) {
            for (int j = 0; j < numOfCols ; j++){
                byteArr[counter] =((Integer)mazeMat[i][j]).byteValue();
                counter++;
            }
        }
        return byteArr;
    }

}
