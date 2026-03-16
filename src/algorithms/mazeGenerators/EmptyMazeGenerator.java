package algorithms.mazeGenerators;

public class EmptyMazeGenerator extends AMazeGenerator {
    @Override
    public Maze generate(int rows, int columns) {
        maze = new Maze(rows, columns);
        //initiate the empty maze
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                maze.setMaze(i, j, 0);
            }
        }
        //initiallize start position
        Position start = new Position((int) ((Math.random()) * rows), 0, null);
        maze.setMaze(start.getRowIndex(), start.getColumnIndex(), 0);
        maze.setStart(start);
        //initiallize goal position
        Position goal = new Position((int) ((Math.random()) * rows), columns-1, null);
        maze.setMaze(goal.getRowIndex(), goal.getColumnIndex(), 0);
        maze.setGoal(goal);
        return maze;
    }
}
