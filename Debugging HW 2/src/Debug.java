/**
 * A business card generator based on given user information.
 *
 * <p>Purdue University -- CS18000 -- Fall 2021</p>
 *
 * @author Aneeshkrishna Parthasarathy
 * @version August 23, 2021
 */
import java.util.Scanner;
public class Debug{
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println ("Enter your name: ");
        String firstName = scanner.next();
        String lastName = scanner.next();

        System.out.println("Enter your age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter your position: ");
        String occupation = scanner.nextLine();

        System.out.println(firstName + " " + lastName);
        System.out.println("Age: " + age);
        System.out.println("Occupation: " + occupation);

    }
}