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


        int length = 0;

        System.out.println(PROMPT_ONE);
        String fName = scan.nextLine();
        length += fName.length();
        String fLetter = fName.substring(0, 1).toLowerCase();
        String lLetter = fName.substring(fName.length() - 1, fName.length()).toLowerCase();
        fName = fLetter + lLetter;

        System.out.println(PROMPT_TWO);
        String lName = scan.nextLine();
        length += lName.length();
        String nameTwo = lName.substring(0, 2).toUpperCase();
        lName = nameTwo;

        System.out.println(PROMPT_THREE);
        int age = scan.nextInt();
        length += Integer.toString(age).length();
        String ageBinary = String.format("%4s", Integer.toBinaryString(age % 10));
        ageBinary = String.format("%4s", ageBinary).replace(" ", "0");
        String result = age / 10 + lName + fName + ageBinary;
        scan.nextLine();

        System.out.println(PROMPT_FOUR);
        String address = scan.nextLine();
        length += address.length();
        address = address.replaceAll("\\s", "");
        address = address.toUpperCase();
        result += address;

        System.out.println(PROMPT_FIVE);
        String city = scan.nextLine();
        length += city.length();
        city = city.toUpperCase();
        city = city.substring(0, 2);
        result += " " + city;

        System.out.println(PROMPT_SIX);
        String state = scan.nextLine();
        length += state.length();
        state = state.toUpperCase();
        int one = (int) state.charAt(0);
        int two = (int) state.charAt(1);
        int sum = one + two;
        result += sum;

        System.out.println(PROMPT_SEVEN);
        int zipCode = scan.nextInt();
        length += Integer.toString(zipCode).length();
        int firstDigit = zipCode / 10000;
        int thirdDigit = zipCode % 1000;
        thirdDigit = thirdDigit / 100;
        int digitSum = firstDigit + thirdDigit;
        result += digitSum;
        scan.nextLine();

        System.out.println(PROMPT_EIGHT);
        String phone = scan.nextLine();
        length += phone.length();
        result += phone.substring(phone.length() - 4, phone.length());

        result = length + result;


        result = result.replace("O", "");
        result = result.replace("I", "");

        System.out.println("The Assigned User String is " + result);


    }


} //End Main method


//End CreateNewUser.class