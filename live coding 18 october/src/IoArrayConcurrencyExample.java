import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class IoArrayConcurrencyExample {
    public class IOArrayConcurrencyExample {

    public static int[] readArrayFromFile(String fileName) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(fileName));
        String[] stringNumbers = reader.readLine().split(" ");
        int[] numbers = new int[stringNumbers.length];
        for (int i = 0; i < stringNumbers.length; i++) {
            numbers[i] = Integer.parseInt(stringNumbers[i]);
            if(numbers[i] < 0){
                throw new InvalidArrayValueException("Negative number");
            }
        }
    }
}

    public static void main (String [] args) {
        //if(args.length < 1) {
            System.out.println("Provide the filename");
       // }
        String fileName;
        try {
            fileName = args[0];
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Provide the filename");
            return;
        }
        try {
            int[] numbers = readArrayFromFile(fileName);
            for (int num: numbers) {
                System.out.print(num+ " ");
            }
            System.out.println();
            Thread[] addThread = new Thread[numbers.length];
            Thread[] multipleThread = new Thread[numbers.length];
            for(int i = 0; i < numbers.length; i++) {
                addThread[i] = new Thread(new AddTask(numbers, i));
                addThread[i].start();
            }
            for (int i = 0; i < numbers.length; i++) {
                addThread[i].join();
            }
            for (int i = 0; i < numbers.length; i++) {
                multiplyThread[i] = new Thread(new MultiplyTask(numbers, i));
                multiplyThread[i].join();
            }
        } catch (IOException e) {
            System.out.println(" IO Exception happened:");
        } catch (InvalidArrayValueException e) {
            System.out.println("Error " + e.getMessage());
        }
    }
}
