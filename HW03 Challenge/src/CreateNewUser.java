import java.util.Locale;
import java.util.Scanner;

/**
 * HW-03 -- CreateNewUser
 * <p>
 * This program takes in input from System.in
 * performs string manipulation and returns a user String
 *
 * @author Aneesh Krishna Parthasarathy, L04
 * @version Sep 5, 2024
 */

public class CreateNewUser {

    //List of public static final strings provided to prevent typos

    public static final String PROMPT_ONE = "Enter Customer First Name:";
    public static final String PROMPT_TWO = "Enter Customer Last Name:";
    public static final String PROMPT_THREE = "Enter Customer Age:";
    public static final String PROMPT_FOUR = "Enter Customer Street Address:";
    public static final String PROMPT_FIVE = "Enter Customer City:";
    public static final String PROMPT_SIX = "Enter Customer State:";
    public static final String PROMPT_SEVEN = "Enter Customer Zip Code:";
    public static final String PROMPT_EIGHT = "Enter Customer Phone Number:";
    public static final String OUTPUT = "The Assigned User String is ";

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int size = 0;

        System.out.println(PROMPT_ONE);
        String firstName = scan.nextLine();
        size += firstName.length();
        String firstLetter = firstName.substring(0, 1).toLowerCase();
        String lastLetter = firstName.substring(firstName.length() - 1, firstName.length()).toLowerCase();
        firstName = firstLetter + lastLetter;

        System.out.println(PROMPT_TWO);
        String lastName = scan.nextLine();
        size += lastName.length();
        String firstLetterTwo = lastName.substring(0, 2).toUpperCase();
        lastName = firstLetterTwo;

        System.out.println(PROMPT_THREE);
        int age = scan.nextInt();
        size += Integer.toString(age).length();
        String binary = String.format("%4s", Integer.toBinaryString(age % 10));
        binary = String.format("%4s", binary).replace(" ", "0");
        String result = age / 10 + lastName + firstName + binary;
        scan.nextLine();

        System.out.println(PROMPT_FOUR);
        String address = scan.nextLine();
        size += address.length();
        address = address.replaceAll("\\s", "");
        address = address.toUpperCase();
        result += address;

        System.out.println(PROMPT_FIVE);
        String city = scan.nextLine();
        size += city.length();
        city = city.toUpperCase();
        city = city.substring(0, 2);
        result += " " + city;

        System.out.println(PROMPT_SIX);
        String state = scan.nextLine();
        size += state.length();
        state.toUpperCase();
        int asciiFirst = (int) state.charAt(0);
        int asciiSecond = (int) state.charAt(1);
        int sum = asciiFirst + asciiSecond;
        result += sum;

        System.out.println(PROMPT_SEVEN);
        int zip = scan.nextInt();
        size += Integer.toString(zip).length();
        int first = zip / 10000;
        int third = zip / 100;
        third = third % 10;
        int sum2 = third + first;
        String stringSum = Integer.toString(sum2);
        result += stringSum;
        scan.nextLine();

        System.out.println(PROMPT_EIGHT);
        String phoneNumber = scan.nextLine();
        size += phoneNumber.length();
        result += phoneNumber.substring(phoneNumber.length() - 4);
        result = size + result;



        result = result.replace("O", "");
        result = result.replace("I", "");



        System.out.println("The Assigned User String is " + result);
    }
} //End Main method
//End CreateNewUser.class