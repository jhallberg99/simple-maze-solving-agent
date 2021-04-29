import java.util.ArrayList;
import java.util.Stack;

/**
 * MemoryRobot class extended from RobotClass, traverses a
 * maze using an iterative depth-first algorithm.
 * @author Jacob Hållberg
 */
public class MemoryRobot extends RobotClass {
    Stack<Position> currentPath;
    ArrayList<Position> visitedPositions;

    public MemoryRobot(Maze m){
        super(m);

        currentPath = new Stack<>();
        currentPath.push(position);

        visitedPositions = new ArrayList<>();
        visitedPositions.add(position);
    }

    @Override
    public void move() {
        Position north = position.getPosToNorth();
        Position south = position.getPosToSouth();
        Position west = position.getPosToWest();
        Position east = position.getPosToEast();

        if(maze.isMovable(north) && !hasVisited(north)){
            setPosition(north);
        }
        else if(maze.isMovable(east) && !hasVisited(east)){
            setPosition(east);
        }
        else if(maze.isMovable(south) && !hasVisited(south)){
            setPosition(south);
        }
        else if(maze.isMovable(west) && !hasVisited(west)){
            setPosition(west);
        }
        else{
            currentPath.pop();
            position = currentPath.peek();
        }
    }

    private void setPosition(Position p){
        position = p;
        currentPath.push(p);
        visitedPositions.add(p);
    }

    private boolean hasVisited(Position p){
        boolean found = false;
        for (int i = 0; i < visitedPositions.size() && !found; i++) {
            if(p.equals(visitedPositions.get(i))){
                found = true;
            }
        }
        return found;
    }
}
