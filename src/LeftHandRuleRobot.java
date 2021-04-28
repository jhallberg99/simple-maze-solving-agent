
public class LeftHandRuleRobot extends RobotClass {
    private int direction;

    public LeftHandRuleRobot(Maze m){
        super(m);
        direction = 1;
    }

    @Override
    public void move() {
        Position north = position.getPosToNorth();
        Position south = position.getPosToSouth();
        Position west = position.getPosToWest();
        Position east = position.getPosToEast();

        switch (direction){
            case 1: if(maze.isMovable(west)){
                        position = west;
                        direction = 4;
                    }else if(maze.isMovable(north)){
                        position = north;
                    }else direction = 2;
                break;
            case 2: if(maze.isMovable(north)){
                        position = north;
                        direction = 1;
                    }else if(maze.isMovable(east)){
                        position = east;
                    }else direction = 3;
                break;
            case 3: if(maze.isMovable(east)){
                        position = east;
                        direction = 2;
                    }else if(maze.isMovable(south)){
                        position = south;
                    }else direction = 4;
                break;
            case 4: if(maze.isMovable(south)){
                        position = south;
                        direction = 3;
                    }else if(maze.isMovable(west)){
                        position = west;
                    }else direction = 1;
                break;
        }
    }
}
