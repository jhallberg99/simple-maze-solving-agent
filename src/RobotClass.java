/**
 * Abstract RobotClass class implementing the Robot interface.
 *
 * @author Jacob Hållberg (ens19jbg)
 */
public abstract class RobotClass implements Robot{
    protected Maze maze;
    protected Position position;

    /**
     * Constructs a "robot" to traverse a maze.
     *
     * @param maze - Maze for the robot to traverse.
     */
    public RobotClass(Maze maze){
        this.maze = maze;
        position = maze.getStart();
    }

    /**
     * Method intended to implement the algorithm moving the robot one step.
     */
    public abstract void move();

    /**
     * Returns the current position of the robot.
     *
     * @return - The current position.
     */
    public Position getPosition(){
        return position;
    }

    /**
     * Checks if the robot has reached the goal of the maze.
     *
     * @return - Boolean, true if robot has reached goal, false if not.
     */
    public boolean hasReachedGoal() {
        return maze.isGoal(position);
    }

}
