import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.StringReader;

import static org.junit.jupiter.api.Assertions.*;

public class TestMaze {
    Maze maze;

    @BeforeEach
    public void setup(){
        String mazeString =
                  "*S******\n"
                + "* * *  *\n"
                + "* * ** *\n"
                + "*      *\n"
                + "****** *\n"
                + "*G     *\n"
                + "********\n";

        StringReader mazeReader = new StringReader(mazeString);
        maze = new Maze(mazeReader);
    }

    @AfterEach
    public void teardown(){
        maze = null;
    }

    @Test
    public void testIsMovableToWall(){
        Position wall = new Position(2,0);

        assertFalse(maze.isMovable(wall));
    }

    @Test
    public void testIsMovableOutOfBounds(){
        Position outOfBounds = new Position(0, -1);

        assertFalse(maze.isMovable(outOfBounds));
    }

    @Test
    public void testIsMovableTrue(){
        Position movablePosition = new Position(1,1);

        assertTrue(maze.isMovable(movablePosition));
    }

    @Test
    public void testIsGoalTrue(){
        Position goal = new Position(1,5);

        assertTrue(maze.isGoal(goal));
    }

    @Test
    public void testIsGoalFalse(){
        Position notGoal = new Position(2,5);

        assertFalse(maze.isGoal(notGoal));
    }

    @Test
    public void testGetStart(){
        Position start = new Position(1,0);
        assertEquals(start, maze.getStart());
    }

    @Test
    public void testGetNumColumns(){
        assertEquals(8, maze.getNumColumns());
    }

    @Test
    public void testGetNumRows(){
        assertEquals(7, maze.getNumRows());
    }
}
