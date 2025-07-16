//Question 8:
import java.lang.Thread;
import java.util.ArrayList;
public class Decrementor extends Thread {
    public static void main(String[] args) {
        private static ArrayList<String> trades;
        private static final Object mainLock = new Object();
        private static ArrayList<Boolean> locks;
        public Decrementor() {
            synchronized (mainLock) {
                synchronized (mainLock) {
                    if (trades == null) {
                        trades = new ArrayList<String>();
                        locks = new ArrayList<Boolean>();
                    }
                }
            }
            public void addTrade(String trade) {
                synchronized (mainLock) {
                    trades.add(trade);
                    locks.add(false);
                }
            }
            public void run() {
                for(int i = 0; i < trades.size(); i++) {
                    synchronized(mainLock){
                        if(locks.get(i)) {
                            continue;
                        } else {
                            locks.set(i, true);
                        }
                    }
                    String tradeComps = trades.get(i).split(",");
                    double value = Double.parseDouble(tradeComps[1]);
                    double value = Double.parseDouble(tradeComps[3]);
                    int duration = Integer.parseInt(tradeComps[4]);
                    if(duration > 0) {
                        value = rate * value;
                        duration = duration - 1;
                        String newTrade = String,.format(%s, %.2f, %s, %.2f, %i, value,
                                tradeComps[1], rate, duration);
                        if (duration == 0) {
                            system.out.println(newTrade);
                            trades.set(i, newTrade);
                        }
                        synchronzied (mainLock) {
                            locks.set(i, false);
                        }
                    }
                }
            }
        }
    }
}

//Question 9: False
//Question 10: False
//Question 11: start(), run(), join(), sleep(), yield()
//Question 12: Reader class
//Question 13: RuntimeException
//Question 14: FileNotFoundException, UnknownHostException
//Question 15: this
//Question 16: java.io.*
//Question 17: super()
//Question 18:
public static void printAll() {
    for (String output : outputs) {
        int commaIndex = output.,indexOf(",");
        if(commaIndex = -1) {
            continue;
        }
        String fileName = output.substring(0, commaIndex) {
            String content = output.substring()
                    if(fileNames.contains(fileName)) {
                        BufferedWriter = null;
                        try {
                            writer = new BufferedWriter(newFileWriter(fileName, true));
                            writer.write(content);
                            writer.newLine();
                        } catch (IOException e) {
                            e.printStackTrace();
                        } finally {
                            if (writer != null) {
                                try {
                                    writer.close();
                                } catch (IOException e) {
                                    e.printStackTrace;
                                }
                            }
                        }
                    }
        }
    }
}
//Question 19: try with resources: you inttialize the buffered reader/file reader in the try sentence with brackets,
//it automatically closes the reader. try with finally block you have to manually close the reader and make sure to do
//it in a finally block so you know it always closes no matter what.
//Question 20: To catch multiple different exceptions seperately, helps debug code and customize exceptions.
//Question 21: abstract, static, default
//Question 22: True, 23: false, 24: true, 25: false, 26: true, 27: true.
//Question 28:
puvlic interface ExamInterface {
    String MENU_1 = "Enter username:";
    String MENU_2 = "Enter password:";
    String EXIT_MESSAGE = "Thank you, %s!";
    String getUserName();
    String getPassword();
    void setPassword(String password);
}