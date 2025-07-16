import java.util.Scanner;

/**
 * PJ-01 -- ChessElo
 *
 * This program presents a menu
 * for calculating a player's chess Elo
 * with the given conditions.
 *
 * @author Deona Julary, Lab 29930-L37
 * @version September 19, 2024
 */

public class ChessElo2 {
    public static final String WELCOME_MESSAGE = "Welcome to the Chess Elo Calculator!";
    public static final String MAIN_MENU = "Please Select an Operation\n"
            + "1 - Single Match\n" + "2 - Tournament Results\n"
            + "3 - Exit";
    public static final String SINGLE_MATCH = "Please Enter Player 1's Elo followed by a hyphen '-' " +
            "then the Outcome followed by Player 2's Elo.";
    public static final String TOURNAMENT_RESULTS = "Please Enter the Tournament String to be Calculated.";
    public static final String MATCH_OUTCOME = "The Result of the Single Match is ";
    public static final String TOURNAMENT_OUTCOME = "The Final Tournament Results are ";
    public static final String CONFIRMATION = "Are You Sure You Want to Exit?";
    public static final String INVALID_INPUT = "Invalid Input! Try again";
    public static final String THANK_YOU = "Thank You For Using the Chess Elo Calculator!";

    public static final int CONSTANT_K = 25;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(WELCOME_MESSAGE);
        //  This is the first statement the user sees
        //  when the program is run.
        boolean isRunning = true; // to determine whether the main menu loop should keep running or not

        while (isRunning) {
            System.out.println(MAIN_MENU);
            String operations = sc.nextLine();
            //  While isRunning is true, the system will print out
            //  the main menu statement that prompts the user
            //  to select an operation.

            if (operations.equals("1")) {
                singleMatchChoice(sc);
                //  If the user chooses operation 1, the system will
                //  call for the single match choice.
            } else if (operations.equals("2")) {
                tournamentResultsChoice(sc);
                //  If the user chooses operation 2, the system will
                //  call for the tournament results choice.
            } else if (operations.equals("3")) {
                isRunning = !exitChoice(sc);
                //  If the user chooses operation 3, the system will
                //  call for the exit choice. The boolean variable
                //  isRunning is updated to reflect this choice.
                if (!isRunning) {
                    System.out.println(THANK_YOU);
                    //  If the user wants to exit, the "thank you"
                    //  message is printed.
                }
            } else {
                System.out.println(INVALID_INPUT);
                //  If the user enters an invalid input, the
                //  invalid input message is printed.
            }
        }
        sc.close();
        //  We close the scanner once the loop ends.
    }

    private static void singleMatchChoice(Scanner sc) {
        System.out.println(SINGLE_MATCH);
        //  The single match statement is printed after
        //  we select the single match operation.
        String userInput = sc.nextLine();
        //  The user's input is read using scanner.
        int player1ChessElo = 0;  //  player 1's starting Elo
        int player2ChessElo = 0;  //  player 2's starting Elo
        boolean isPlayer1 = true; //  keep track of which player's Elo is being read
        // I initialized the variable to true because the first part of the
        // user's input corresponds to Player 1's Elo.
        boolean player1Wins = false;  // to track if Player1 wins
        //  set to false because Player 1 hasn't won yet

        for (int i = 0; i < userInput.length(); i++) {
            //  for loop is to check each character and
            //  see when the switch to Player 2's Elo is
            char c = userInput.charAt(i);  // checks for the current character every time the for loop is run
            if (c == '-') {
                isPlayer1 = false;
                //  if the character is a '-', isPlayer1 turns false
                //  and Player 2's Elo will be read
            } else if (c == 'W') {
                player1Wins = true;
                //  if a 'W' is detected, Player 1 wins the match (true)
            } else if (c == 'L') {
                player1Wins = false;
                //  if a 'L' is detected, Player 1 loses the match (false)
            } else if (c >= '0' && c <= '9') {
                //  if the character is a #, we create the Elo for each player
                if (isPlayer1) {
                    player1ChessElo = player1ChessElo * 10 + (c - '0');
                } else {
                    player2ChessElo = player2ChessElo * 10 + (c - '0');
                    //  If Player 1 is being read right now, we make their Elo
                    //  using the formula given in the prompt. 'c' is a #,
                    //  so using ASCII, I converted the character to its
                    //  integer value. This made most sense to me because
                    //  we were dealing with letters, numbers, and symbols.
                    //  I multiply by 10 so for every character read, so we can
                    //  update the previous current value (like shifting decimal places).
                    //  The same logic applies to Player 2.
                }
            }
        }

        double expectedScorePlayer1 = expectedScore(player1ChessElo, player2ChessElo);
        //  The expected score method is shown later
        //  in the program, but the method takes two
        //  parameters of the two Elos to calculate
        //  the expected score of each player.
        double expectedScorePlayer2 = 1 - expectedScorePlayer1;
        //  Because the expected scores add to one, I subtracted
        //  Player 1's expected score to find Player 2's.

        int player1Score = 0;
        int player2Score = 0;
        //  I set the scores equal to 0 before the game begins.
        if (player1Wins) {
            player1Score = 1;
        } else {
            player2Score = 1;
        }
        //  If Player 1 wins, their score is set to 1.
        //  If Player 2 wins, their score is set to 1 (else).

        int newChessElo1 = calculateNewElo(player1ChessElo, expectedScorePlayer1, player1Score);
        int newChessElo2 = calculateNewElo(player2ChessElo, expectedScorePlayer2, player2Score);
        //  We use the calculateNewElo method (shown later) to calculate
        //  the new Elo of the player based on their previous Elo,
        //  expected score, and actual score.

        System.out.println(MATCH_OUTCOME + newChessElo1 + "-" + newChessElo2);
        //  The single match outcome is printed with the new Elos of each player.
    }

    private static void tournamentResultsChoice(Scanner sc) {
        System.out.println(TOURNAMENT_RESULTS);
        //  The tournament results statement is printed after
        //  we select the tournament results operation.
        String userInput = sc.nextLine();
        //  The user's input is read using scanner.
        int competitorElo = 0;
        int opponentElo = 0;
        // We set the Elo for the competitor and opponent to 0
        // to begin with.
        boolean isCompetitorElo = true;
        // I created a boolean to help me keep track
        //  of which player's Elo is being read. I initialized the
        //  variable to true because the first part of the user's input
        //  corresponds to the competitor's Elo.
        boolean competitorWins = false; //
        // I created a boolean to track if competitor wins
        //  set to false because competitor hasn't won yet
        String result = ""; // I created an empty String to store all the results of the opponents.
        boolean isFirstOpponent = true; //
        //  I created a boolean to check if it was the first
        //  opponent the competitor was facing or not.

        for (int i = 0; i < userInput.length(); i++) {
            //  for loop is to check each character and
            //  see when the switch to Player 2's Elo is
            char c = userInput.charAt(i);
            //  checks for the current character
            //  every time the for loop is run
            if (c == '-') {
                //  if the character is a '-', isCompetitorElo turns false
                //  and the opponent's Elo will be read
                if (isCompetitorElo) {
                    //  If isCompetitorElo is true, then the system
                    //  will switch from reading the Competitor's
                    //  Elo to the Opponent's Elo.
                    isCompetitorElo = false;
                } else {
                    double expectedScoreCompetitor = expectedScore(competitorElo, opponentElo);
                    //  We calculate the expected score of the competitor
                    //  against the opponent using the expectedScore method.
                    int competitorScore = 0;
                    int opponentScore = 0;
                    // We set the score for the competitor and opponent to 0
                    // to begin with.
                    if (competitorWins) {
                        competitorScore = 1;
                    } else {
                        opponentScore = 1;
                    }
                    //  If the competitor wins, their score is set to 1.
                    //  If the opponent wins, their score is set to 1 (else).

                    competitorElo = calculateNewElo(competitorElo, expectedScoreCompetitor, competitorScore);
                    opponentElo = calculateNewElo(opponentElo, 1 - expectedScoreCompetitor, opponentScore);
                    //  We use the calculateNewElo method (shown later) to calculate
                    //  the new Elo of the player based on their previous Elo,
                    //  expected score, and actual score.

                    //  The following if-else statement adds on the results
                    //  of every opponent's Elo's to the empty result string.
                    if (isFirstOpponent) {
                        result = result + opponentElo; //  very first opponent in String
                        isFirstOpponent = false;
                        //  change isOpponent to false after it has been read
                    } else {
                        result = result + "-" + opponentElo;
                        //  adding a dash for later opponents
                    }
                    opponentElo = 0;
                    //  The opponentElo is reset after the match is over
                    //  so it will be 0 at the start of the next match
                }
            } else if (c == 'W') {
                competitorWins = true;
                //  if a 'W' is detected, Player 1 wins the match (true)
            } else if (c == 'L') {
                competitorWins = false;
                //  if a 'L' is detected, Player 1 loses the match (false)
            } else if (c >= '0' && c <= '9') {
                //  if the character is a #, we create the Elo for each player
                if (isCompetitorElo) {
                    competitorElo = competitorElo * 10 + (c - '0');
                } else {
                    opponentElo = opponentElo * 10 + (c - '0');
                    //  If Competitor is being read right now, we make their Elo
                    //  using the formula given in the prompt. 'c' is a #,
                    //  so using ASCII, I converted the character to its
                    //  integer value. This made most sense to me because
                    //  we were dealing with letters, numbers, and symbols.
                    //  I multiply by 10 so for every character read, so we can
                    //  update the previous current value (like shifting decimal places).
                    //  The same logic applies to Opponent.
                }
            }
        }

        double expectedScoreCompetitor = expectedScore(competitorElo, opponentElo);
        //  We calculate the expected score of the competitor
        //  against the opponent using the expectedScore method.
        int competitorScore = 0;
        int opponentScore = 0;
        //  We set the scores to 0 before seeing who won.
        if (competitorWins) {
            competitorScore = 1;
        } else {
            opponentScore = 1;
        }
        //  If Competitor wins, their score is set to 1.
        //  If Opponent wins, their score is set to 1 (else).
        competitorElo = calculateNewElo(competitorElo, expectedScoreCompetitor, competitorScore);
        opponentElo = calculateNewElo(opponentElo, 1 - expectedScoreCompetitor, opponentScore);
        //  We use the calculateNewElo method (shown later) to calculate
        //  the new Elo of the competitor & opponent based on their previous Elo,
        //  expected score, and actual score.


        if (isFirstOpponent) {
            result = result + opponentElo;
            //  If we are reading the first opponent, then the opponent's
            //  Elo gets added to the result string.
        } else {
            result = result + "-" + opponentElo;
            //  adding a dash for later opponents
        }

        System.out.println(TOURNAMENT_OUTCOME + competitorElo + "-" + result);
        //  The tournament outcome is printed with the Elo of
        //  the competitor and the String result.
    }

    private static boolean exitChoice(Scanner sc) {
        while (true) {
            //  Using a while loop, we create an infinite loop
            //  that asks the user if they want to exit.
            //  The confirmation message is printed as long
            //  as the user wants to exit.
            System.out.println(CONFIRMATION);
            //  The confirmation statement is printed after
            //  we select the exit operation.
            String response = sc.nextLine().toLowerCase();
            //  Using scanner, we read the user's response
            //  and immediately convert it to lowercase so
            //  we can go through the if-else statement below
            //  more seamlessly.
            if (response.equals("yes") || response.equals("y")) {
                return true;
                //  If the user's response is yes or y, the user exits.
            } else if (response.equals("no") || response.equals("n")) {
                return false;
                //  If the user's response is no or n, the user stays.
            } else {
                System.out.println(INVALID_INPUT);
                //  The invalid input message is printed if
                //  the user gives an invalid input.
            }
        }
    }

    /**
     * Calculates the expected score between two players.
     *
     * @param playerElo the Elo rating of the player whose Elo is being read first
     * @param opponentElo the Elo rating of the player's opponent
     * @return a double representing the Elo of Player 1
     */

    private static double expectedScore(int playerElo, int opponentElo) {
        double rPlayer1 = Math.pow(10, playerElo / 400.0);
        double rPlayer2 = Math.pow(10, opponentElo / 400.0);
        //  Using Math.pow to form exponents, I inputted the formulas
        //  given in the prompt to calculate the r values for both players.
        return rPlayer1 / (rPlayer1 + rPlayer2);
        // Above is the formula to calculate expected score.
    }

    /**
     * Calculates the new Elo after being updated
     * between two planets.
     *
     * @param currentElo current Elo rating of the player that is being read
     * @param expectedScore expected score based on the player's & opponent's Elo ratings
     * @param actualScore actual score after calculating seeing you
     * @return an int representing the new updated Elo after calculating
     * it from the currentElo, expectedScore, & actualScore
     */

    private static int calculateNewElo(int currentElo, double expectedScore, int actualScore) {
        return (int) (currentElo + CONSTANT_K * (actualScore - expectedScore));
        //  From the prompt, we calculate the updated Elo from the results
        //  and utilize our constant K we set at the beginning of our code
        //  to do so.
    }
}