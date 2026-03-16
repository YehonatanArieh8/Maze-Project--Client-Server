package algorithms.search;

// Abstract class representing the base structure for search algorithms
public abstract class ASearchingAlgorithm implements ISearchingAlgorithm {

    protected String name;
    protected int numOfStates;
    protected Solution sol;

    // Constructor initializes internal fields
    public ASearchingAlgorithm() {
        this.name = null;
        this.numOfStates = 0;
        this.sol = null;
    }

    // Returns the name of the algorithm
    @Override
    public String getName() {
        return name;
    }

    // Returns how many states were evaluated
    public int getNumOfStates() {
        return numOfStates;
    }

    // Returns the solution found
    public Solution getSol() {
        return sol;
    }

    // Sets the algorithm's name
    public void setName(String name) {
        this.name = name;
    }

    // Sets the number of states evaluated
    public void setNumOfStates(int numOfStates) {
        this.numOfStates = numOfStates;
    }

    // Sets the solution
    public void setSol(Solution sol) {
        this.sol = sol;
    }

    // Returns number of evaluated states as string
    public String getNumberOfNodesEvaluated() {
        return String.valueOf(numOfStates);
    }
}
