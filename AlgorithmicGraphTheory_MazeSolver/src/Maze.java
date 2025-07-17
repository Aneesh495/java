/**
 * Represents a Maze
 * <p>Purdue University -- CS18000 -- 2024</p>
 *
 * @author Aneeshkrishna Parthasarathy
 * @version 2024-11-26
 */
public class Maze { //start of maze class.
    private final int[] end;
    private final char[][] grid;
    private final String name;
    private final int[] start;
    private int[][] path;

    public Maze(String name, char[][] grid, int[] start, int[] end) { //maze constructor start.
        this.name = name;
        this.grid = grid;
        this.start = start;
        this.end = end;
        this.path = null;
    } //end maze constructor.

    public String getName() {
        return name;
    }

    public int[] getEnd() {
        return end;
    }

    public char[][] getGrid() {
        return grid;
    }

    public int[][] getPath() {
        return path;
    }

    public void setPath(int[][] path) {
        this.path = path;
    }

    public int[] getStart() {
        return start;
    }

    public String pathString() { //start pathString method.
        if (path == null) { //if path is null.
            return "Could not solve Maze";
        } //end if.
        String result = name + "\nMoves: " + path.length + "\nStart\n"; //starting stuff.

        StringBuilder builder = new StringBuilder(); //initialize string builder.
        builder.append(result); //adds result string to string builder.
        for (int[] input : path) { //start for.
            builder.append(input[0]);
            builder.append("-");
            builder.append(input[1]);
            builder.append("\n");
        } //end for.
        builder.append("End"); //add end line.
        return builder.toString();
    } //end pathString method.

    @Override
    public String toString() { //start toString method.
        String result = name + "\nStart: " + start[0] + "-" + start[1] + "\nEnd: " + end[0] + "-" + end[1] + "\n";
        StringBuilder builder = new StringBuilder(); //initialize string builder.
        builder.append(result); //adds initial string result to builder.
        for (char[] i : grid) { //start for 1.
            for (int j = 0; j < i.length; j++) { //start for 2.
                builder.append(i[j]); //adds to builder string.
                if (j < (i.length - 1)) { //start if.
                    builder.append(",");
                } //end if.
            } //end for 2.
            builder.append("\n");
        } //end for 2.
        return builder.toString();
    } //end toString method.
} //end maze class.
