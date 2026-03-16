package algorithms.search;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

// Implements the Breadth First Search algorithm
public class BreadthFirstSearch extends ASearchingAlgorithm {

    protected Queue<AState> q; // Queue used to explore states in BFS order

    // Constructor initializes the queue and sets algorithm name
    public BreadthFirstSearch() {
        super();
        q = new LinkedList<>();
        setName("Breadth First Search");
    }

    // Helper method that expands neighbors of the current state
    public void check(ISearchable domain) {
        AState curr = q.peek();
        q.remove(curr);
        ArrayList<AState> neighbors = domain.getAllPossibleStates(curr);

        for (AState neighbor : neighbors) {
            if (!neighbor.isVisited()) {
                numOfStates++;
                neighbor.setVisited(true);
                setTheNeighbor(neighbor, curr);
                q.add(neighbor);
            }
        }
    }

    // Sets the neighbor's parent and updates cost from current state
    void setTheNeighbor(AState neighbor, AState curr) {
        neighbor.setParent(curr);
        neighbor.setCost(curr.getCost() + 1);
    }

    // Solves the given searchable domain using BFS logic
    @Override
    public Solution solve(ISearchable domain) {
        domain.clear();
        AState start = domain.getStartState();
        start.setVisited(true);
        q.add(start);

        while (!q.isEmpty()) {
            check(domain);
        }

        AState goal = domain.getGoalState();

// Check if path exists
        if (!goal.isVisited() || goal.getParent() == null) {
            return new Solution();
        }

        sol = new Solution();
        sol.setArr(goal, start);
        return sol;
    }
}
