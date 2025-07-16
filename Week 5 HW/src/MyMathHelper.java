import java.util.Scanner;

public class MyMathHelper {

    public static final String WELCOME_MESSAGE = "Welcome to My Math Helper!";
    public static final String MAIN_MENU_ONE = "Please Select an Operation";
    public static final String MAIN_MENU_TWO = "1 - Calculate Greatest Common Denominator";
    public static final String MAIN_MENU_THREE = "2 - Perform Prime Factorization";
    public static final String MAIN_MENU_FOUR = "3 - Exit";
    public static final String GCD_NOTIFICATION = "Ready to Calculate Greatest Common Denominator";
    public static final String PF_NOTIFICATION = "Ready to Perform Prime Factorization";
    public static final String INPUT_ONE = "Please Enter an Integer";
    public static final String INPUT_TWO = "Please Enter a Second Integer";
    public static final String GCD_OUTPUT = "The Greatest Common Denominator is ";
    public static final String PF_OUTPUT = "The Prime Factorization is ";
    public static final String EXIT_MESSAGE = "Thank you for using My Math Helper!";
    public static final String INVALID_MENU_SELECTION = "Invalid selection!";
    public static final String INVALID_INPUT = "Invalid Input - Returning to Main Menu";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(WELCOME_MESSAGE);
        boolean isTrue = true;

        while (isTrue) {
            System.out.println(MAIN_MENU_ONE);
            System.out.println(MAIN_MENU_TWO);
            System.out.println(MAIN_MENU_THREE);
            System.out.println(MAIN_MENU_FOUR);
            String selection = scanner.nextLine();

            switch (selection) {
                case "1":
                    System.out.println(GCD_NOTIFICATION);
                    System.out.println(INPUT_ONE);
                    int a = scanner.nextInt();
                    scanner.nextLine();

                    if (a <= 0) {
                        System.out.println(INVALID_INPUT);
                        break;
                    }

                    System.out.println(INPUT_TWO);
                    int b = scanner.nextInt();
                    scanner.nextLine();

                    if (b <= 0) {
                        System.out.println(INVALID_INPUT);
                        break;
                    }

                    // Use Euclid's Algorithm to calculate the GCD
                    while (b != 0) {
                        int temp = b;
                        b = a % b;
                        a = temp;
                    }

                    System.out.println(GCD_OUTPUT + a);
                    break;

                case "2":
                    System.out.println(PF_NOTIFICATION);
                    System.out.println(INPUT_ONE);
                    int primeFactorizationInput = scanner.nextInt();
                    scanner.nextLine();

                    if (primeFactorizationInput < 2) {
                        System.out.println(INVALID_INPUT);
                        break;
                    }

                    int c = primeFactorizationInput;
                    System.out.println(PF_OUTPUT);

                    int j = 2;
                    while (j <= c) {
                        if (c % j == 0) {
                            System.out.print(j);
                            c /= j;
                            if (c != 1) {
                                System.out.print(" x ");
                            }
                        } else {
                            j++;
                        }
                    }
                    System.out.println(); //Moves to next line
                    break;
                case "3":
                    System.out.println(EXIT_MESSAGE);
                    isTrue = false;
                    break;
                default:
                    System.out.println(INVALID_MENU_SELECTION);
                    break;
            }
        }// End main
    }
}// End class
//GCD INVALID = NEGATIVE NUMBERS
//PRIME FACT INVALID = LESS THAN 2