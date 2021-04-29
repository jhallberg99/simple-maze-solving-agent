/**
 * LeftHandRuleRobot class extended from RobotClass. Moves through the maze
 * by giving the robot a direction to face and lets it follow the wall with
 * its "left hand" until it reaches the goal.
 *
 * @author Jacob Hållberg (ens19jbg)
 */
public class LeftHandRuleRobot extends RobotClass {
    private String direction;

    /**
     * Constructs a "robot" to be used to traverse a maze. Initializes the robot to face north.
     *
     * @param m - Maze for the robot to traverse.
     */
    public LeftHandRuleRobot(Maze m){
        super(m);
        direction = "north";
    }

    /**
     * Given the direction the robot faces, tries to move left if possible,
     * otherwise forward if possible, if not then the robot rotates its perspective
     * 90 degrees clockwise and tries again.
     */
    @Override
    public void move() {
        Position north = position.getPosToNorth();
        Position south = position.getPosToSouth();
        Position west = position.getPosToWest();
        Position east = position.getPosToEast();
        boolean changedPos = false;

        while (!changedPos){
            switch (direction) {
                case "north":
                    if (maze.isMovable(west)) {
                        position = west;
                        direction = "west";
                        changedPos = true;
                    } else if (maze.isMovable(north)) {
                        position = north;
                        changedPos = true;
                    } else direction = "east";
                    break;
                case "east":
                    if (maze.isMovable(north)) {
                        position = north;
                        direction = "north";
                        changedPos = true;
                    } else if (maze.isMovable(east)) {
                        position = east;
                        changedPos = true;
                    } else direction = "south";
                    break;
                case "south":
                    if (maze.isMovable(east)) {
                        position = east;
                        direction = "east";
                        changedPos = true;
                    } else if (maze.isMovable(south)) {
                        position = south;
                        changedPos = true;
                    } else direction = "west";
                    break;
                case "west":
                    if (maze.isMovable(south)) {
                        position = south;
                        direction = "south";
                        changedPos = true;
                    } else if (maze.isMovable(west)) {
                        position = west;
                        changedPos = true;
                    } else direction = "north";
                    break;
            }
        }
    }
}
