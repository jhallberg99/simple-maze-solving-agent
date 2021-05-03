import java.util.ArrayList;
import java.util.Stack;

/**
 * MemoryRobot class extended from RobotClass. Traverses a
 * maze using an iterative depth-first algorithm.
 *
 * @author Jacob Hållberg (ens19jbg)
 */
public class MemoryRobot extends RobotClass {
    private Stack<Position> currentPath;
    private ArrayList<Position> visitedPositions;

    /**
     * Constructs a "robot" to traverse a maze.
     *
     * @param m - Maze for the robot to traverse.
     */
    public MemoryRobot(Maze m){
        super(m);

        currentPath = new Stack<>();
        currentPath.push(position);

        visitedPositions = new ArrayList<>();
        visitedPositions.add(position);
    }

    /**
     * Moves the robot to a new unvisited position, adds it to the currentPath Stack
     * and the visitedPositions arrayList. If no new unvisited position is available the robot
     * takes a step back by popping the Stack and moves to the position at the top of the stack.
     */
    @Override
    public void move() {
        Position north = position.getPosToNorth();
        Position south = position.getPosToSouth();
        Position west = position.getPosToWest();
        Position east = position.getPosToEast();

        if(maze.isMovable(north) && notVisited(north)){
            setPosition(north);
        }
        else if(maze.isMovable(east) && notVisited(east)){
            setPosition(east);
        }
        else if(maze.isMovable(south) && notVisited(south)){
            setPosition(south);
        }
        else if(maze.isMovable(west) && notVisited(west)){
            setPosition(west);
        }
        else{
            currentPath.pop();
            position = currentPath.peek();
        }
    }

    /**
     * Sets the position of a robot to a new one, saves it in the currentPath stack
     * and the visitedPositions arrayList.
     *
     * @param p - Position to move to.
     */
    private void setPosition(Position p){
        position = p;
        currentPath.push(p);
        visitedPositions.add(p);
    }

    /**
     * Checks if a position has not been visited before.
     *
     * @param p - Position to check.
     * @return - Boolean depending on whether the position has been visited or not.
     *           False if visited, true if not visited.
     */
    private boolean notVisited(Position p){
        for (int i = 0; i < visitedPositions.size(); i++) {
            if(p.equals(visitedPositions.get(i))){
                return false;
            }
        }
        return true;
    }
}
