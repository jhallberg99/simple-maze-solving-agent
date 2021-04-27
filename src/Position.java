import java.util.Objects;

/**
 * Position class with two integers representing the two axes.
 * @author Jacob Hållberg (ens19jbg)
 */
public class Position {
    private int x;
    private int y;

    /**
     * Construct Position object by defining the x and y value.
     * @param x
     * @param y
     */
    public Position(int x, int y){
        this.x = x;
        this.y = y;
    }

    /**
     * Returns the x value stored in the position.
     * @return x
     */
    public int getX(){
        return this.x;
    }

    /**
     * Returns the y value stored in the position.
     * @return y
     */
    public int getY(){
        return this.y;
    }

    /**
     * Returns the position below the object position.
     * @return The position below.
     */
    public Position getPosToSouth(){
        return new Position(x, y+1);
    }

    /**
     * Returns the position above the object position.
     * @return The position above.
     */
    public Position getPosToNorth(){
        return new Position(x, y-1);
    }

    /**
     * Returns the position to the left the object position.
     * @return The position to the left.
     */
    public Position getPosToWest(){
        return new Position(x-1, y);
    }

    /**
     * Returns the position to the right the object position.
     * @return The position to the right.
     */
    public Position getPosToEast(){
        return new Position(x+1, y);
    }

    /**
     * Checks if an object is equal to the position.
     * @param o - Object to check
     * @return boolean
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Position position = (Position) o;
        return x == position.x && y == position.y;
    }

    /**
     * Enables the position to be used as keys in a hash table
     * @return
     */
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}