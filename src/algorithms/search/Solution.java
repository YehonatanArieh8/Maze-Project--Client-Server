package algorithms.search;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Stack;

// Represents the solution path resulting from a search algorithm
public class Solution implements Serializable {

    private ArrayList<AState> path;  // Final solution path
    private Stack<AState> stack;     // Helper stack used to reverse the path

    // Constructor initializes the path list and helper stack
    public Solution() {
        path = new ArrayList<>();
        stack = new Stack<>();
    }

    // Pushes a state onto the stack if it is part of the solution
    public void setAstate(AState state) {
        if (state != null)
            stack.push(state);
    }

    // Builds the stack by pushing all states from goal to start (in reverse order)
    public void setArr(AState temp, AState start) {
        while (temp != null && temp != start) {
            setAstate(temp);
            temp = temp.getParent();
        }
        if (temp != null) {
            setAstate(start);
        }

        setAstate(start);
    }

    // Builds the final ordered path by popping from the stack into the path list
    public ArrayList<AState> getSolutionPath() {
        while (!stack.isEmpty()) {
            path.add(stack.pop());
        }
        return path;
    }
}
