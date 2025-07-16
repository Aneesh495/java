//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
import java.util.Random;
public class GuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int attempts = 3;
        String playAgain;
        do {
            int correctNumber = random.nextInt(20) + 1;
            int guess;
            int remainingAttempts = attempts;
            System.out.println("Welcome to the Guessing Game!");
            System.out.println("You have " + attempts + " attempts to guess a number between 1-20");

            while(remainingAttempts > 0) {
                System.out.println("Enter your guess: ");
                        guess = scanner.nextInt();
                if (guess < 1 || guess > 20)
                {
                    System.out.println ("Invalid guess! Please enter a number between 1 and 20.");
                } else if (guess < correctNumber)
                {
                    remainingAttempts --;
                    System.out.println("too low! Remaining attempts: " + remainingAttempts);
                } else if (guess > correctNumber) {
                    remainingAttempts --;
                    System.out.println("Too high! Remaining attempts " + remainingAttempts);
                }
                else {
                    System.out.println("Congratulations! You guess the correct number!");
                    break;
                }
                if (remainingAttempts == 0){
                    System.out.println("Sorry, you have run out of attempts! The correct number was " + correctNumber);
                }
            }
            System.out.println("Do you want to play again? (yes/no: ");
            playAgain = scanner.nextLine();
        } while (playAgain.equalsIgnoreCase("yes"));
        System.out.println("Thank you for playing! Goodbye.");
        scanner.close();
    }
}