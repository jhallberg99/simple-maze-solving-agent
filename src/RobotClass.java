
public abstract class RobotClass implements Robot{
    protected Maze maze;
    protected Position position;

    public RobotClass(Maze maze){
        this.maze = maze;
        position = maze.getStart();
    }

    public abstract void move();

    public Position getPosition(){
        return position;
    }

    public boolean hasReachedGoal() {
        return maze.isGoal(position);
    }

}
