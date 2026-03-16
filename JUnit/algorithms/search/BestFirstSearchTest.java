package algorithms.search;

import algorithms.mazeGenerators.Maze;
import algorithms.mazeGenerators.MyMazeGenerator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BestFirstSearchTest {

    private Maze maze;
    private SearchableMaze searchableMaze;
    private BestFirstSearch bfs;

    @BeforeEach
    public void setup() {
        MyMazeGenerator mg = new MyMazeGenerator();
        maze = mg.generate(50, 50);  // מבוך גדול יחסית לבדיקה טובה
        searchableMaze = new SearchableMaze(maze);
        bfs = new BestFirstSearch();
    }

    @Test
    public void testSolutionNotNull() {
        Solution solution = bfs.solve(searchableMaze);
        assertNotNull(solution, "Solution object should not be null");
        assertNotNull(solution.getSolutionPath(), "Solution path should not be null");
    }

    @Test
    public void testPathStartsAtStartPosition() {
        Solution solution = bfs.solve(searchableMaze);
        List<AState> path = solution.getSolutionPath();

        assertFalse(path.isEmpty(), "Solution path should not be empty");
        AState startState = path.get(0);
        assertEquals(maze.getStartPosition().toString(), startState.toString(), "Path should start at the maze's start position");
    }

    @Test
    public void testPathEndsAtGoalPosition() {
        Solution solution = bfs.solve(searchableMaze);
        List<AState> path = solution.getSolutionPath();

        AState endState = path.get(path.size() - 1);
        assertEquals(maze.getGoalPosition().toString(), endState.toString(), "Path should end at the maze's goal position");
    }
    @Test
    public void testHandleNullInput() {
        assertThrows(NullPointerException.class, () -> {bfs.solve(null);
        }, "Should throw exception when input is null");
    }
    @Test
    public void testNumberOfNodesEvaluatedIsReasonable() {
        bfs.solve(searchableMaze);
        int evaluatedNodes = Integer.parseInt(bfs.getNumberOfNodesEvaluated());
        assertTrue(evaluatedNodes > 0, "Algorithm should evaluate at least one node");
        assertTrue(evaluatedNodes < 5000, "Algorithm should not evaluate too many nodes on a 50x50 maze");
    }

    @Test
    public void testNoLoopsInPath() {
        Solution solution = bfs.solve(searchableMaze);
        List<AState> path = solution.getSolutionPath();

        for (int i = 1; i < path.size() - 1; i++) {
            for (int j = i + 1; j < path.size(); j++) {
                assertNotEquals(path.get(i).toString(), path.get(j).toString(), "Path should not contain loops or repeated positions");
            }
        }
    }

    @Test
    public void testPathLengthIncreasesOnLargerMaze() {
        Maze smallMaze = new MyMazeGenerator().generate(10, 10);
        Maze bigMaze = new MyMazeGenerator().generate(50, 50);

        Solution smallSolution = bfs.solve(new SearchableMaze(smallMaze));
        Solution bigSolution = bfs.solve(new SearchableMaze(bigMaze));

        assertTrue(bigSolution.getSolutionPath().size() >= smallSolution.getSolutionPath().size(), "Path in big maze should be longer or equal to small maze");
    }
}
