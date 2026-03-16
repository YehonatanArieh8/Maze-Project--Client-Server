package algorithms.search;

// Interface for all searching algorithms
public interface ISearchingAlgorithm {

    // Solves a given searchable domain using a specific algorithm
    Solution solve(ISearchable domain);

    // Returns the name of the algorithm
    String getName();

    // Returns the number of nodes evaluated during the search
    String getNumberOfNodesEvaluated();
}
