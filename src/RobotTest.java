import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.Reader;

/**
 * RobotTest class - contains main method that tests the robot traversing the maze to find the goal.
 * @author Jacob Hållberg (ensj19jbg)
 */
public class RobotTest {
    public static void main(String[] args){

        try {
            // Read a file and pass it as an argument for a maze to be created
            Reader r = new FileReader(args[0]);
            Maze maze = new Maze(r);

            //Create a new robot and move it until it reaches the goal.
            RandomRobot robot = new RandomRobot(maze);
            while(!robot.hasReachedGoal()){
                robot.move();
                //Print the new position of the robot.
                Position p = robot.getPosition();
                System.out.println("(" + p.getY() + "," + p.getX() + ")");
            }

            //If the while-loop is completed the robot has found the end goal.
            System.out.println("Robot completed maze!");
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("File missing");
        }
        catch(FileNotFoundException e){
            System.out.println("File not found");
            return;
        }
        catch (IllegalArgumentException e){
            System.out.println("Wrong maze format");
            return;
        }
    }
}
