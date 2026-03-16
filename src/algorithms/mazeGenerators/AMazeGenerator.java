package algorithms.mazeGenerators;

public abstract class AMazeGenerator implements IMazeGenerator{
    protected Maze maze;

    @Override
    public long measureAlgorithmTimeMillis(int rows , int cols){
        long startTime = System.currentTimeMillis();
        generate(rows, cols);
        long endTime = System.currentTimeMillis();
        return (endTime-startTime);
    }

}
