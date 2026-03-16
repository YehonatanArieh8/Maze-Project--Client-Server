package algorithms.maze3D;

import algorithms.mazeGenerators.IMazeGenerator;
import algorithms.mazeGenerators.Maze;

public abstract class AMaze3DGenerator implements IMaze3DGenerator {
    protected Maze3D maze;

    @Override
    public long measureAlgorithmTimeMillis(int x , int y, int z){
        long startTime = System.currentTimeMillis();
        generate(x, y, z);
        long endTime = System.currentTimeMillis();
        return (endTime-startTime);
    }
}
