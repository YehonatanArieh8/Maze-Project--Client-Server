package algorithms.search;

import java.util.PriorityQueue;

// Implements the Best First Search algorithm using a priority queue
public class BestFirstSearch extends BreadthFirstSearch {

    // Constructor initializes with algorithm name and a priority queue
    public BestFirstSearch() {
        super();
        setName("Best First Search");
        q = new PriorityQueue<>();
    }

    // Returns the name of the algorithm
    @Override
    public String getName() {
        return name;
    }

    // Handles neighbor logic specific to Best First Search (can be extended)
    @Override
    void setTheNeighbor(AState neighbor, AState curr) {
        // Implementation would go here if needed
    }
}
