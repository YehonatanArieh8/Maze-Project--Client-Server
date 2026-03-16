package algorithms.search;

import java.io.Serializable;

// Represents a state in a maze, used by search algorithms
public class MazeState extends AState implements Serializable {

    private int x;
    private int y;
    private int content;

    public MazeState(AState parent, double cost, int x, int y , int content) {
        super(parent, cost);
        this.x = x;
        this.y = y;
        this.content = content;
    }

    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public int getContent() {
        return content;
    }

    @Override
    public String toString() {
        return "{" + x + "," + y + "}";
    }

    // Hash code for identifying the state (based on coordinates)
    @Override
    public int hashCode() {
        return x + y;
    }

    // Checks equality based on coordinates
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        MazeState other = (MazeState) obj;
        return this.x == other.x && this.y == other.y;
    }
}
