import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestPosition {
    Position p;
    int x = 2;
    int y = 4;

    @BeforeEach
    public void setup(){
        p = new Position(x, y);
    }

    @AfterEach
    public void teardown(){
        p = null;
        assertNull(p);
    }

    @Test
    public void testGetX(){
        assertEquals(x, p.getX());
    }

    @Test
    public void testGetY(){
        assertEquals(y, p.getY());
    }

    @Test
    public void testGetPosToSouth(){
        Position pSouth = p.getPosToSouth();
        int xSouth = pSouth.getX();
        int ySouth = pSouth.getY();

        assertEquals(x, xSouth);
        assertEquals(y+1, ySouth);
    }

    @Test
    public void testGetPosToNorth(){
        Position pNorth = p.getPosToNorth();
        int xNorth = pNorth.getX();
        int yNorth = pNorth.getY();

        assertEquals(x, xNorth);
        assertEquals(y-1, yNorth);
    }

    @Test
    public void testGetPosToWest(){
        Position pWest = p.getPosToWest();
        int xWest = pWest.getX();
        int yWest = pWest.getY();

        assertEquals(x-1, xWest);
        assertEquals(y, yWest);
    }

    @Test
    public void testGetPosToEast(){
        Position pEast = p.getPosToEast();
        int xEast = pEast.getX();
        int yEast = pEast.getY();

        assertEquals(x+1, xEast);
        assertEquals(y, yEast);
    }

    @Test
    public void testEqualsTrue(){
        Position pNew = new Position(x, y);
        assertTrue(p.equals(pNew));
    }

    @Test
    public void testEqualsFalse(){
        Position pNew = new Position(x+1, y);
        assertFalse(p.equals(pNew));
    }
}