package algorithms.search;

import java.util.ArrayList;

// Implements the Depth First Search algorithm
public class DepthFirstSearch extends ASearchingAlgorithm {

    // Constructor sets the algorithm's name
    public DepthFirstSearch() {
        super();
        setName("Depth First Search");
    }

    // Solves the given searchable domain using recursive DFS
    @Override
    public Solution solve(ISearchable domain) {
        domain.clear();
        AState start = domain.getStartState();
        start.setVisited(true);
        start.setCost(0);

        update(start, domain); // Start the recursive traversal

        AState goal = domain.getGoalState();
        sol = new Solution();
        sol.setArr(goal, start);

        return sol;
    }

    // Recursive method to explore and update neighbor states
    private void update(AState currentState, ISearchable domain) {
        currentState.setVisited(true);
        ArrayList<AState> neighbors = domain.getAllPossibleStates(currentState);

        for (AState neighbor : neighbors) {
            if (!neighbor.isVisited()) {
                numOfStates++;
                neighbor.setCost(currentState.getCost() + 1);
                neighbor.setParent(currentState);
                update(neighbor, domain);
            } else {
                if (neighbor.getCost() > currentState.getCost() + 1) {
                    neighbor.setCost(currentState.getCost() + 1);
                    neighbor.setParent(currentState);
                }
            }
        }
    }
}
