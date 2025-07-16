import java.util.Scanner;

/**
 * HW-06 -- Jeopardy
 * This program allows the moderator
 * to set up a game of Jeopardy in
 * which two players can compete.
 *
 * @author Aneesh Krishna
 *
 * @version October 2, 2024
 */

public class Jeopardy {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ClueInfo[] clues = new ClueInfo[5];
        int p1Score = 0;
        int p2Score = 0;
        int presentPlayer = 1;

        System.out.println("Welcome to Jeopardy!");
        System.out.println("Moderator - Please enter the categories, point values, questions, and answers below.");

        for (int i = 0; i < 5; i++) {
            System.out.println("Enter category for clue " + (i + 1) + ":");
            String category = sc.nextLine();
            System.out.println("Enter point value for clue " + (i + 1) + ":");
            int points = Integer.parseInt(sc.nextLine());
            System.out.println("Enter clue " + (i + 1) + ":");
            String clue = sc.nextLine();
            System.out.println("Enter correct response for clue " + (i + 1) + "(in question form):");
            String accurateResponse = sc.nextLine();

            clues[i] = new ClueInfo(category, points, clue, accurateResponse);
        }

        for (int i = 0; i < 5; i++) {
            System.out.print("Player " + presentPlayer);
            System.out.println(", choose a category for the next clue. Below are the options:");
            for (ClueInfo clue : clues) {
                if (!clue.isCompleted()) {
                    System.out.println(clue.getCategory() + " for " + clue.getPoints());
                }
            }

            String pickedCategory = sc.nextLine();
            ClueInfo chosenClue = null;

            for (ClueInfo clue : clues) {
                if (clue.getCategory().equalsIgnoreCase(pickedCategory) && !clue.isCompleted()) {
                    chosenClue = clue;
                    break;
                }
            }

            if (chosenClue != null) {
                System.out.println("The clue is: " + chosenClue.getClue());

                System.out.println("Player 1, enter your response:");
                String p1Response = sc.nextLine();
                System.out.println("Player 2, enter your response:");
                String p2Response = sc.nextLine();

                boolean p1Correct = p1Response.equalsIgnoreCase(chosenClue.getCorrectResponse());
                boolean p2Correct = p2Response.equalsIgnoreCase(chosenClue.getCorrectResponse());

                chosenClue.setCompleted(true);

                if (p1Correct) {
                    System.out.println("Player 1 is correct!");
                    p1Score += chosenClue.getPoints();
                }
                if (p2Correct) {
                    System.out.println("Player 2 is correct!");
                    p2Score += chosenClue.getPoints();
                }

                System.out.println("Player 1 current score: " + p1Score);
                System.out.println("Player 2 current score: " + p2Score);

                if (p1Correct && !p2Correct) {
                    presentPlayer = 1;
                } else if (p2Correct && !p1Correct) {
                    presentPlayer = 2;
                }
            }
        }

        if (p1Score > p2Score) {
            System.out.print("Congratulations Player 1! You are the winner!");
            System.out.println("The final score is " + p1Score + "-" + p2Score + "!");
        } else if (p2Score > p1Score) {
            System.out.print("Congratulations Player 2! You are the winner");
            System.out.println("The final score is " + p2Score + "-" + p1Score + "!");
        } else {
            System.out.println("It's a tie! Both players have the same score.");
        }

        sc.close();
    }
}