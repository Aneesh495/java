import java.io.*;
import java.util.ArrayList;
import java.util.List;
//imports^
/**
 * Represents a Maze Solver
 * <p>Purdue University -- CS18000 -- 2024</p>
 *
 * @author Aneeshkrishna Parthasarathy
 * @version 2024-11-26
 */
//javadoc^
public class MazeSolver { //start of MazeSolver class.
    private Maze maze; //private field to store the maze.
    public MazeSolver() { //maze solver constructor.
        this.maze = null;
    }

    public void readMaze(String fileName) throws InvalidMazeException, IOException { //start of readMaze method.
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) { //initialize buffered reader.
            String mazeName = reader.readLine().trim(); //stores the name of maze in string mazeName
            if (mazeName.trim().isEmpty() || mazeName.isEmpty()) { //if name is empty.
                throw new InvalidMazeException("Maze name is invalid."); //throws exception because maze is empty.
            } //end if.
            String start = reader.readLine(); //reads next line to retrieve starting coordinates.
            if (!start.startsWith("Start: ")) { //if it doesn't start with "Start: "
                throw new InvalidMazeException("Start line is invalid."); //improper signature to start.
            } //end if.
            String[] startingPoint = start.substring(7).split("-");
            if (startingPoint.length != 2) { //if starting coordinates are not 2d.
                throw new InvalidMazeException("Starting coordinates are invalid.");
            } //end if.
            int startingRow = Integer.parseInt(startingPoint[0]); //converts starting row to integer.
            int startingColumn = Integer.parseInt(startingPoint[1]); //converts starting column to integer.
            String end = reader.readLine();
            if (!end.startsWith("End: ")) { //start if.
                throw new InvalidMazeException("End line is invalid");
            } //end if.
            String[] endingPoint = end.substring(5).split("-"); //splits array by -
            if (endingPoint.length != 2) { //if ending point isn't 2d.
                throw new InvalidMazeException("Ending coordinates are invalid.");
            } //end if.
            int endingRow = Integer.parseInt(endingPoint[0]); //converts end row to integer.
            int endingColumn = Integer.parseInt(endingPoint[1]); //converts end column to integer.
            List<char[]> grid = new ArrayList<>();
            String input = ""; //initialize input string.
            while ((input = reader.readLine()) != null) { //keeps reading lines from file.
                char[] rowValues = input.replace(",", "").toCharArray();
                grid.add(rowValues); //adds to grid.
            } //end while.
            if (grid.isEmpty()) { //if grid is empty throw error.
                throw new InvalidMazeException("Maze cannot be empty.");
            } //end if.
            int rows = grid.get(0).length; //get # of rows.
            for (char[] ch : grid) { //parse through grid.
                if (ch.length != rows) { //if maze is a jagged array.
                    throw new InvalidMazeException("Maze is not rectangular");
                } //end if.
                for (char c : ch) { //parse through points.
                    if (c != 'P' && c != 'W') { //rubbing points.
                        throw new InvalidMazeException("Maze consists of Invalid values");
                    } //end if.
                } //end parsing 1.
            } //end parsing 2
            if (startingRow < 0 || startingRow >= grid.size() || startingColumn < 0 || startingColumn >= rows) {
                throw new InvalidMazeException("Starting point is not in the maze.");
            } //invalid starting point.
            if (endingRow < 0 || endingRow >= grid.size() || endingColumn < 0 || endingColumn >= rows) {
                throw new InvalidMazeException("Ending point is not in the maze.");
            } //invalid ending point.
            if (grid.get(startingRow)[startingColumn] == 'W') {
                throw new InvalidMazeException("Starting point is not accessible");
            } //starting point is a wall.
            if (grid.get(endingRow)[endingColumn] == 'W') {
                throw new InvalidMazeException("Ending point is not accessible");
            } //ending point is a wall.
            char[][] mazeGrid = new char[grid.size()][];
            for (int i = 0; i < grid.size(); i++) {
                mazeGrid[i] = grid.get(i);
            }
            this.maze = new Maze(mazeName, mazeGrid, new int[]{startingRow, startingColumn}, new int[]{endingRow,
                    endingColumn});
        } catch (NumberFormatException nfe) { //number format exception handling.
            throw new InvalidMazeException("Starting or ending coordinate is not an integer.");
        } catch (IOException io) { //file IO handling.
            throw new IOException("File cannot be found/cannot be read.");
        } //end catch.
    } //end readMaze method.

    public void solveMaze() { //start solveMaze method.
        if (this.maze == null) { //if maze is empty/null.
            throw new IllegalStateException("Maze has not been initialized.");
        } //end if.

        int[] start = maze.getStart(); //starting position.
        int[] end = maze.getEnd(); //ending position.
        char[][] grid = maze.getGrid();
        List<int[]> path = new ArrayList<>(); // To store the solution path
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        /**
         * Represents a Maze Solver
         * <p>Purdue University -- CS18000 -- 2024</p>
         *
         * @author Aneeshkrishna Parthasarathy
         * @version 2024-11-26
         */
        class DFSHelper { //helper class.
            boolean dfs(int row, int col) { //helper dfs method.
                if (row < 0 || col < 0 || row >= grid.length || col >= grid[0].length || grid[row][col] == 'W' ||
                        visited[row][col]) {
                    return false; //invalid point.
                } //end if.
                visited[row][col] = true; //point has been visited.
                path.add(new int[]{row, col});
                if (row == end[0] && col == end[1]) {
                    return true; //end has been found.
                } //end if.
                if (dfs(row - 1, col) || dfs(row + 1, col) || dfs(row, col - 1) ||
                        dfs(row, col + 1)) {
                    return true; //valid path has been found.
                }
                path.remove(path.size() - 1);
                return false;
            } //end dfs method.
        } //end helper class.

        DFSHelper helper = new DFSHelper(); //initialize new object helper.
        boolean pathFound = helper.dfs(start[0], start[1]);

        if (pathFound) { //if path was found.
            int[][] pathArray = new int[path.size()][2];
            for (int i = 0; i < path.size(); i++) { //start for.
                pathArray[i] = path.get(i);
            } //end for.
            maze.setPath(pathArray);
        } else { //start else & end if.
            maze.setPath(new int[0][0]);
        } //end else.
    } //end solveMaze method.

    public void writeSolution(String fileName) { //start writeSolution method.
        if (maze == null) { //if maze is null or empty.
            System.err.println("Maze can not be solved since it has not been initialized");
            return;
        } //end if.
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) { //initialize print writer.
            pw.println(maze.getName());
            pw.println("Moves: " + maze.getPath().length);
            pw.println("Start");
            for (int i = 0; i < maze.getPath().length; i++) { //start for.
                int[] path = maze.getPath()[i];
                if (path != null) { //if path is not null.
                    pw.println(path[0] + "-" + path[1]);
                } //end if.
            } //end for.
            pw.println("End");
        } catch (IOException e) { //start catch.
            e.printStackTrace();
        } //end catch.
    } //end writeSolution method.
} //end mazeSolver class.
