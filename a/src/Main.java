import java.util.ArrayList;
import java.io.*;
import java.io.PrintWriter;

public class Main {

    public static void main(String[] args) {
        ArrayList<String> fileNames = new ArrayList<>();
        ArrayList<String> outputs = new ArrayList<>();
        outputs.add("pfp.txt,amma");
        outputs.add("abc.txt,appa");
        outputs.add("dce.txt,ananya");
        outputs.add("fgh.txt,krishna");
        fileNames.add("pfp.txt");
        fileNames.add("abc.txt");
        fileNames.add("dce.txt");
        fileNames.add("fgh.txt");
    }
    public static void printAll(ArrayList<String> fileNames, ArrayList<String> outputs) {
        int indexOfComma = 0;
        int numberOfFiles = fileNames.size();
        int numberOfOutputs = outputs.size();
        String content = "";
        String fileName = "";
        for (int i=0; i<numberOfFiles; i++) {
            try (PrintWriter pw = new PrintWriter(new FileOutputStream(new File(fileNames.get(i))))){
                for (int j=0; j<numberOfOutputs; j++) {
                    indexOfComma = outputs.get(j).indexOf(",");
                    content = outputs.get(j).substring(indexOfComma + 1);
                    fileName = outputs.get(j).substring(0, indexOfComma);
                    if (fileName.equals(fileNames.get(i))) {
                        pw.write(content);
                    }
                }
            } catch (FileNotFoundException fne) {
                fne.printStackTrace();
            }
        }
    }
}
