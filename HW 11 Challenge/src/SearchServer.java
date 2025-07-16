import java.net.*;
import java.util.ArrayList;
import java.io.*;
//imports ^
/**
 * HW-11 -- SearchServer.java
 * <p>
 * This program creates a SearchServer
 *
 * @author Aneesh Krishna Parthasarathy, L04
 * @version November 05, 2024
 */
public class SearchServer {
    private static final int PORT_NUMBER = 1025;
    private static ArrayList<String[]> data = new ArrayList<>();

    public static void main(String[] args) {
        if (args.length == 0) { //start of if statement
            System.err.println("Error encountered: Please specify a database file as a command-line argument " +
                    "to continue."); //error statement when no file is given to read from.
            return;
        } //end of if statement
        String filename = args[0]; //String representation of filename to read from.
        loadDatabase(filename); //load database will be defined later.
        try (ServerSocket ss = new ServerSocket(PORT_NUMBER)) { //make a new server socket for the searchserver
            System.out.println("Searching the server on port number" + PORT_NUMBER); //start the server on port number
            while (true) { //start of while loop.
                try (Socket client = ss.accept();
                     BufferedReader br = new BufferedReader(new InputStreamReader(client.getInputStream())); //begin br
                     PrintWriter pw = new PrintWriter(client.getOutputStream(), true)) { //initialize pw
                    String information = br.readLine(); //store the information from the file in a string
                    ArrayList<String> match = new ArrayList<>(); //initialize an array list to store matches
                    for (String[] text : data) {
                        String topic = text[1]; //store the topic of the search in a string
                        String desc = text[2]; //store the description of the search in a string
                        if (topic.contains(information) || desc.contains(information)) {
                            //check to see if either the topic or description contains the information we are searching
                            match.add(topic); //add the topic to list of matches
                        } //end of if statement
                    } //end of for loop
                    if (match.isEmpty()) { //start of if statement
                        pw.println("NO RESULTS FOUND");
                    } else { //start of else statement & end of if statement
                        pw.println(String.join(";", match));
                        int selectedIndex = Integer.parseInt(br.readLine());
                        String[] selectedEntry = data.get(selectedIndex);
                        pw.println(selectedEntry[2]);
                    } //end of else statement
                } catch (IOException | NumberFormatException e) {
                    e.printStackTrace();
                } //end of catch statement
            } //end of server & end of while loop
        } catch (IOException io) {
            io.printStackTrace(); //error handling
        }
    } //end of main method.

    private static void loadDatabase(String file) { //start of load database method.
        try (BufferedReader read = new BufferedReader(new FileReader(file))) {
            String info; //string to read from file.
            while ((info = read.readLine()) != null) { //keeps reading until there is nothing left to read on file.
                String[] thing = info.split(";"); //split info text by semicolon to differentiate info.
                data.add(thing); //add each "thing" separation to data arraylist.
            } //end of while loop
        } catch (IOException io) { //end of try statement and start of catch statement.
            System.out.println("Error encountered while loading database: " + io.getMessage());
        } //end of catch statement.
    } //end of loadDatabase method.
} //end of search server class.