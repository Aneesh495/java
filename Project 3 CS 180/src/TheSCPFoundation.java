import java.util.ArrayList;
import java.io.IOException;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.File;

/**
 * PJ 03 -- SCP Foundation
 * <p>
 * This program creates a SCP Foundation class
 *
 * @author Aneesh Krishna Parthasarathy, L04
 * @version October 25, 2024
 */

public class TheSCPFoundation {
    public static void main(String[] args) {
        try {
            File df = new File("input.txt");
            FileReader fs = new FileReader(df);
            BufferedReader bf = new BufferedReader(fs);
            ArrayList<String> content = new ArrayList<>();
            String info = bf.readLine();
            while (info != null) {
                content.add(info);
                info = bf.readLine();
            }
            bf.close();
            String[] fileNamesArray = content.get(0).split(" ");
            String scpIDMod = null;
            String scpDataMod = null;
            String idResearcher = null;
            String dataResearcher = null;
            String addRr = null;
            int addResearcherItemNumber = -1;
            for (int i = 0; i < content.size(); i++) {
                if (content.get(i).equals("4")) {
                    scpIDMod = content.get(i + 1);
                    scpDataMod = content.get(i + 2);
                } else if (content.get(i).equals("5")) {
                    idResearcher = content.get(i + 1);
                    dataResearcher = content.get(i + 2);
                } else if (content.get(i).equals("6")) {
                    addResearcherItemNumber = Integer.parseInt(content.get(i + 1));
                    addRr = content.get(i + 2);
                }
            }
            FoundationDatabase scpDatabase = new FoundationDatabase(fileNamesArray[0], fileNamesArray[1], fileNamesArray[2]);
            File result = new File(fileNamesArray[3]);
            FileWriter rWriter = new FileWriter(result);
            BufferedWriter product = new BufferedWriter(rWriter);
            product.write("Foundation Database Started");
            product.newLine();
            product.write("1 ");
            product.write(scpDatabase.readSCP() ? "Success" : "Failure");
            product.newLine();
            product.write("2 ");
            product.write(scpDatabase.readResearcher() ? "Success" : "Failure");
            product.newLine();
            product.write("3 ");
            product.write(scpDatabase.autoAssignResearcher() ? "Success" : "Failure");
            product.newLine();
            if (scpIDMod != null) {
                product.write("4 ");
                product.write(scpDatabase.modifySCP(scpIDMod, scpDataMod) ? "Success" : "Failure");
                product.newLine();
            }
            if (idResearcher != null) {
                product.write("5 ");
                product.write(scpDatabase.modifyResearcher(idResearcher, dataResearcher) ? "Success" : "Failure");
                product.newLine();
            }
            if (addRr != null) {
                product.write("6 ");
                product.write(scpDatabase.addResearcher(addResearcherItemNumber, addRr)
                        ? "Success" : "Failure");
                product.newLine();
            }
            product.write("7 ");
            product.write(scpDatabase.outputDatabase() ? "Success" : "Failure");
            product.flush();
            product.close();
        } catch (IOException io) {
            System.out.println("IO Read Failure");
        } catch (NumberFormatException nfe) {
            System.out.println("Command Failure: Invalid Number Format");
        } catch (Exception generalEx) {
            System.out.println("General Command Failure");
        }
    }
}
