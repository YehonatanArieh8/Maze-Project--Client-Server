package algorithms.maze3D;

import algorithms.mazeGenerators.Maze;

public interface IMaze3DGenerator {
    Maze3D generate(int z, int y, int x);
    long measureAlgorithmTimeMillis(int z, int y, int x);
}