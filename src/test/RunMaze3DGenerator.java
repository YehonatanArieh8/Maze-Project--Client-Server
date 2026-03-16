package test;

import algorithms.maze3D.AMaze3DGenerator;
import algorithms.maze3D.IMaze3DGenerator;
import algorithms.maze3D.MyMaze3DGenerator;
import algorithms.maze3D.Maze3D;

public class RunMaze3DGenerator {
    public static void main(String[] args) {
        IMaze3DGenerator gen = new MyMaze3DGenerator();
        System.out.println("=== 3D Maze Generator ===");
        Maze3D maze = gen.generate(5, 5, 5);
        maze.print();
        long time = gen.measureAlgorithmTimeMillis(200,200,200);
        System.out.println("Generation time (ms): " + time);
    }
}