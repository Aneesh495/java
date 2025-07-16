import java.util.ArrayList;

public class Decrementor extends Thread {
    private static ArrayList<String> trades;
    public static final Object gateKeeper = new Object();
    public decrementor() {
        synchronized (gateKeeper) {
            if (trades == null) {
                trades = new ArrayList<String>();
            }
        }
    }
    public synchronized void addTrade(String trade) {
        synchronized (gateKeeper) {
            trades.add(trade);
        }
    }
    public void run() {
        int counter = 0;
        for (String s: trades) {
            synchronized (gateKeeper) {
                counter++;
                ArrayList<String> data = new ArrayList<String>();
                String[] arr = s.split(",");
                for (String d : arr) data.add(d);
                String date = data.get(0);
                double value = Double.parseDouble(data.get(1));
                double cost = Double.parseDouble(data.get(2));
                double rate = Double.parseDouble(data.get(3));
                int duration = Integer.parseInt(data.get(4));
                if (duration > 0) {
                    value = rate * value;
                    duration = duration - 1;
                    if (duration == 0) {
                        System.out.println(date + "," + value + "," + cost + "," + rate + "," + duration + "\n");
                        s = date + "," + value + "," + cost + "," + rate + "," + duration;
                        trades.set(counter, s);
                    }
                }
            }
        }
    }
}
