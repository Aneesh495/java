import java.io.*;

public class practice {
    public static void main(String[] args) {
      //  File f = new File("abc.txt");
      //  FileWriter fr = new FileWriter(f);
       // PrintWriter pw = new PrintWriter(fr);
      //  pw.write("abcdefghi");

        try (PrintWriter pw = new PrintWriter(new FileOutputStream(new File("abc.txt")))) {
            pw.write("bla bla bla");
            pw.write("af ;fjldsklj;dsfljk;adfsjkl;afsd");
        } catch(IOException io) {
            io.printStackTrace();
        }
     //   File f = new File("cde.txt");
     //   FileReader fr = new FileReader(f);
      //  BufferedReader bfr = new BufferedReader(fr);
        try (BufferedReader bfr = new BufferedReader(new FileReader(new File("abc.txt")))) {
          while (true) {
              String content = bfr.readLine();
              if (content == null) {
                  break;
              }
              System.out.println(content);
          }
        } catch (IOException io) {
            io.printStackTrace();
        }
    }
}
