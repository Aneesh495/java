import java.net.*;
import java.io.*;
import javax.swing.*;
//imports^
/**
 * HW-10 -- Search Client
 * <p>
 * This program creates a Search Client
 *
 * @author Aneesh Krishna Parthasarathy, L04
 * @version November 5, 2024
 */
public class SearchClient { //start of SearchClient class.
    public static void main(String[] args) { //start of main method.
        String nameOfHost = JOptionPane.showInputDialog(null, //name of host as String value.
                "Enter the name of the host:", "search client", JOptionPane.QUESTION_MESSAGE);
        String portNumberAsString = JOptionPane.showInputDialog(null, //Port number as string.
                "Enter the port number:", "search client", JOptionPane.QUESTION_MESSAGE);
        int portNumber = Integer.parseInt(portNumberAsString); //integer value to retrieve port number.
        try (Socket sock = new Socket(nameOfHost, portNumber); //try block line 1
             BufferedReader br = new BufferedReader(new InputStreamReader(sock.getInputStream())); //try block line 2.
             PrintWriter pw = new PrintWriter(sock.getOutputStream(), true)) { //start of try block
            JOptionPane.showMessageDialog(null, "Successfully connected to server",
                    "server connection", JOptionPane.INFORMATION_MESSAGE);
            boolean keepSearching = true; //boolean value to initialize while statement.
            while (keepSearching == true) { //start of while loop.
                String infoToSearch = JOptionPane.showInputDialog
                        (null, "Enter what you want to search:",
                                "Search", JOptionPane.QUESTION_MESSAGE);
                if (infoToSearch == null) { //start of if statement.
                    break;
                } //end of if statement
                pw.println(infoToSearch); //use print writer to write the info that is being searched.
                String search = br.readLine(); //String to store search info.
                if (search.equals("NO_RESULTS")) { //start of if statement.
                    JOptionPane.showMessageDialog(null,
                            "No results were found correlated to your search.",
                            "Result of search", JOptionPane.INFORMATION_MESSAGE);
                } else { //end of if statement & start of else statement.
                    String[] searchTitles = search.split(";");
                    String chosenTitle = (String) JOptionPane.showInputDialog(null,
                            "Choose a result:", "search results",
                            JOptionPane.PLAIN_MESSAGE, null, searchTitles, searchTitles[0]);
                    if (chosenTitle != null) { //start of if statement.
                        int chosenIndex = -1; //declare an int value to the chosen index.
                        for (int j = 0; j < searchTitles.length; j++) {
                            if (searchTitles[j].equals(chosenTitle)) {
                                chosenIndex = j;
                                break; //break statement to end it.
                            } //end of if statement.
                        } //end of for loop.
                        pw.println(chosenIndex);
                        String desc = br.readLine();
                        JOptionPane.showMessageDialog(null, desc, "description",
                                JOptionPane.INFORMATION_MESSAGE);
                    } //end of if statement.
                } //end of else statement.
                int continueSearching = JOptionPane.showConfirmDialog(null,
                        "Do you want to run another search?", "continue", JOptionPane.YES_NO_OPTION);
                //check to see if user wants to run another search.
                if (continueSearching == JOptionPane.NO_OPTION) { //start of if statement.
                    keepSearching = false;
                } //end of if statement.
            } //end of while loop.
            JOptionPane.showMessageDialog(null, "Thanks for using our search engine",
                    "bye bye message", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException io) { //end of try statement and start of error handling.
            JOptionPane.showMessageDialog(null, "We couldn't connect to the server. " +
                            "Kindly check your host name and port number and try again at a later time.",
                    "error connecting", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException nfe) { //end of io exception catch statement & start of nfe catch statement.
            JOptionPane.showMessageDialog(null,
                    "You have entered an invalid port number", "port number input error",
                    JOptionPane.ERROR_MESSAGE);
        } //end of number format exception catch statement.
    } //end of main method.
} //end of search client class.