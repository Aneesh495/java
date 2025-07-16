import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
/**
 * A program that reads names from a text file, sorts them, then writes them to another text file.
 *
 * <p>Purdue University -- CS18000 -- Summer 2022</p>
 *
 * @Aneesh Krishna Parthasarathy Purdue CS
 * @version October 9th, 2024.
 */
public class SortNames {
    public static ArrayList<String> readFile(String fileName) throws FileNotFoundException {
        ArrayList<String> list = new ArrayList<>();
        FileReader fr = new FileReader(fileName);
        try (BufferedReader reader = new BufferedReader(fr)) {
            String line;
            while ((line = reader.readLine()) != null) {
                list.add(line); // Add each line (name) to the ArrayList
            }
        } catch (IOException e) {
            // If an IO exception occurs, print the stack trace
            e.printStackTrace();
        }
        return list;
    }

    public static void writeFile(String fileName, ArrayList<String> names) throws FileNotFoundException  {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            for (String name : names) {
                writer.println(name); // Write each name from the ArrayList to the file
            }
        } catch (IOException e) {
            // If an IO exception occurs, print the stack trace
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        ArrayList<String> names;
        System.out.println("Enter filename with unsorted names");
        Scanner sc = new Scanner(System.in);
        String filename = sc.nextLine();
        try {
            names = readFile(filename);
            Collections.sort(names);
            writeFile("sorted_names.txt", names);
        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
            return;
        }
        System.out.println("Sorted names written to sorted_names.txt");
    }
}
