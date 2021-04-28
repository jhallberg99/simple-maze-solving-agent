import java.util.ArrayList;
import java.util.Collections;

/**
 * RandomRobot class extended from RobotClass with positions and a maze to move through at random.
 * @author Jacob Hållberg (ens19jbg)
 */
public class RandomRobot extends RobotClass {
    private Position previousPosition;

    /**
     * Constructs a "robot" to be used to traverse a maze.
     *
     * @param m - Maze for the robot to traverse.
     */
    public RandomRobot(Maze m) {
        super(m);
        previousPosition = position;
    }

    /**
     * Moves the robot to a random neighbouring position that is available.
     * If no new positions is possible, the robot moves back to the previous position.
     */
    @Override
    public void move() {
        ArrayList<Integer> orderList = new ArrayList<>();
        orderList.add(0);
        orderList.add(1);
        orderList.add(2);
        orderList.add(3);
        Collections.shuffle(orderList);

        Position north = position.getPosToNorth();
        Position south = position.getPosToSouth();
        Position west = position.getPosToWest();
        Position east = position.getPosToEast();

        boolean changedPos = false;
        for (int i = 0; i < orderList.size(); i++) {
            if (orderList.get(i) == 0 && maze.isMovable(south) && !south.equals(previousPosition)) {
                setPosition(south);
                changedPos = true;
                break;
            } else if (orderList.get(i) == 1 && maze.isMovable(north) && !north.equals((previousPosition))) {
                setPosition(north);
                changedPos = true;
                break;
            } else if (orderList.get(i) == 2 && maze.isMovable(west) && !west.equals(previousPosition)) {
                setPosition(west);
                changedPos = true;
                break;
            } else if (orderList.get(i) == 3 && maze.isMovable(east) && !east.equals(previousPosition)) {
                setPosition(east);
                changedPos = true;
                break;
            }
        }
        if (!changedPos) {
            setPosition(previousPosition);
        }
    }

    /**
     * Sets the current position to a new one and the previous position to the current one.
     *
     * @param p - New position to set current to.
     */
    private void setPosition(Position p) {
        previousPosition = position;
        position = p;
    }
}