import java.util.ArrayList;
import java.util.Scanner;

/**
 * Maze class with a matrix representing the maze.
 *
 * @author Jacob Hållberg (ens19jbg)
 */

public class Maze {
    private ArrayList<ArrayList<Character>> mazeData = new ArrayList<ArrayList<Character>>();

    /**
     * Construct Maze object from a file using a 2d ArrayList.
     * The file must contain the correct characters for the object to be created.
     *
     * @param r - File reader.
     */
    public Maze(java.io.Reader r){
        Scanner s = new Scanner(r).useDelimiter("(\n)");
        int startFound = 0;
        boolean goalFound = false;

        for(int y=0; s.hasNext(); y++){
            String line = s.next();
            mazeData.add(new ArrayList<Character>());

            for(int x=0; x < line.length(); x++){
                char c = line.charAt(x);

                if(c == 'S'){
                    startFound++;
                }else if (c == 'G'){
                    goalFound = true;
                }

                if(c == ' ' || c == '*' || c == 'S' || c == 'G'){
                    mazeData.get(y).add(c);
                }
                else{
                    throw new IllegalArgumentException();
                }
            }
        }

        if(startFound != 1 || !goalFound){
            throw new IllegalArgumentException();
        }
    }

    /**
     * Checks if a position is possible to move to.
     *
     * @param p - Position to check.
     * @return - Boolean.
     */
    public boolean isMovable(Position p){
        int y = p.getY();
        int x = p.getX();

        try{
            return mazeData.get(y).get(x) != '*';
        }
        catch(IndexOutOfBoundsException e){
            return false;
        }
    }

    /**
     * Checks if a position is the end goal of a maze.
     *
     * @param p - Position to check.
     * @return - Boolean, true if it is the goal, false otherwise.
     */
    public boolean isGoal(Position p){
        int y = p.getY();
        int x = p.getX();

        return mazeData.get(y).get(x) == 'G';
    }

    /**
     * Loops through the maze to find the start position.
     *
     * @return - The start position.
     */
    public Position getStart(){
        for(int y = 0; y < mazeData.size(); y++){
            for(int x = 0; x < mazeData.get(y).size(); x++){
                char c = mazeData.get(y).get(x);
                if(c == 'S'){
                    return new Position(x, y);
                }
            }
        }
        return null;
    }

    /**
     * Loops through the maze to find the row with the maximum number of columns.
     *
     * @return - Maximum number of columns.
     */
    public int getNumColumns(){
        int numColumns = 0;

        for(int y = 0; y < mazeData.size(); y++){
            int rowSize = mazeData.get(y).size();
            if(rowSize > numColumns){
                numColumns = rowSize;
            }
        }

        return numColumns;
    }

    /**
     * Finds the number of rows in the maze.
     *
     * @return - Number of rows.
     */
    public int getNumRows(){
        return mazeData.size();
    }
}
