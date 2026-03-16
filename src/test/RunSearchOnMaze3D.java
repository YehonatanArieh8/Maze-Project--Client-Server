package test;

import algorithms.maze3D.MyMaze3DGenerator;
import algorithms.maze3D.Maze3D;
import algorithms.maze3D.SearchableMaze3D;
import algorithms.search.*;

import java.util.ArrayList;

public class RunSearchOnMaze3D {
    public static void main(String[] args) {
        Maze3D maze = new MyMaze3DGenerator().generate(40, 40, 40);
        SearchableMaze3D searchable = new SearchableMaze3D(maze);
        maze.print();
        System.out.println(maze.getStartPosition());
        System.out.println(maze.getGoalPosition());

        ISearchingAlgorithm[] algorithms = {
                new BreadthFirstSearch(),
                new DepthFirstSearch(),
                new BestFirstSearch()
        };

        for (ISearchingAlgorithm algorithm : algorithms) {
            Solution solution = algorithm.solve(searchable);
            System.out.println("\n" + algorithm.getName() + " - nodes evaluated: " + algorithm.getNumberOfNodesEvaluated());
            System.out.println("Path:");
            ArrayList<AState> path = solution.getSolutionPath();
            for (int i = 1; i < path.size() - 1; i++) {
                System.out.print(i +". " + path.get(i) + " -> ");
            }
            System.out.println();
        }
    }
}
