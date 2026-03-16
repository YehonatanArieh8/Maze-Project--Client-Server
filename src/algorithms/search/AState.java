package algorithms.search;

import java.io.Serializable;
import java.util.Comparator;

// Abstract representation of a state used in search algorithms
public abstract class AState implements Comparator, Comparable, Serializable {

    protected AState parent;      // The state that led to this one
    protected double cost;        // Cost associated with reaching this state
    protected boolean visited;    // Whether this state was already visited

    // Constructor initializes parent and cost, sets visited to false
    public AState(AState parent, double cost) {
        this.parent = parent;
        this.cost = cost;
        this.visited = false;
    }

    // Returns the parent state
    public AState getParent() {
        return parent;
    }

    // Returns the cost of this state
    public double getCost() {
        return cost;
    }

    // Returns whether this state was visited
    public boolean isVisited() {
        return visited;
    }

    // Sets the parent state
    public void setParent(AState parent) {
        this.parent = parent;
    }

    // Sets the cost for this state
    public void setCost(double cost) {
        this.cost = cost;
    }

    // Marks this state as visited or not
    public void setVisited(boolean visited) {
        this.visited = visited;
    }

    // Hash code used for collections (basic implementation based on cost)
    @Override
    public int hashCode() {
        return (int) cost;
    }

    // Equality check can be overridden in subclasses
    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    // Compares two AStates based on cost (natural ordering)
    @Override
    public int compareTo(Object o) {
        AState state = (AState) o;
        return Double.compare(this.getCost(), state.getCost());
    }

    // Compares two AStates for use in priority queues
    @Override
    public int compare(Object o1, Object o2) {
        AState s1 = (AState) o1;
        AState s2 = (AState) o2;
        return Double.compare(s1.getCost(), s2.getCost());
    }
}
