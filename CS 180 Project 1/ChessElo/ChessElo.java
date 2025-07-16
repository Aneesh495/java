import java.math.MathContext;
import java.util.Scanner;

// Your JavaDoc here
public class ChessElo {

    public static final String WELCOME_MESSAGE = "Welcome to the Chess Elo Calculator!";
    public static final String MAIN_MENU = "Please Select an Operation\n" + "1 - Single Match\n" +
            "2 - Tournament Results\n" + "3 - Exit";

    public static final String SINGLE_MATCH = "Please Enter Player 1's Elo followed by a hyphen '-' " +
            "then the Outcome followed by Player 2's Elo.";
    public static final String TOURNAMENT_RESULTS = "Please Enter the Tournament String to be Calculated.";
    public static final String MATCH_OUTCOME = "The Result of the Single Match is ";
    public static final String TOURNAMENT_OUTCOME = "The Final Tournament Results are ";
    public static final String CONFIRMATION = "Are You Sure You Want to Exit?";
    public static final String INVALID_INPUT = "Invalid Input! Try again";
    public static final String THANK_YOU = "Thank You For Using the Chess Elo Calculator!";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean isTrue = true;
        boolean checkConfirmation = true;
        System.out.println(WELCOME_MESSAGE);
        double k = 25;
        while (isTrue) {
            System.out.println(MAIN_MENU);
            String selection = scanner.nextLine();
            switch (selection) {
                case "1":
                    System.out.println(SINGLE_MATCH);
                    String singleMatch = scanner.nextLine();
                    int hyphenCharAt = singleMatch.indexOf("-");
                    String p1elo = singleMatch.substring(0, hyphenCharAt);
                    String matchResult = singleMatch.substring(hyphenCharAt + 1, hyphenCharAt + 2);  // Outcome (W or L)
                    String p2elo = singleMatch.substring(hyphenCharAt + 2);  // Opponent's Elo
                    double elo1 = Double.parseDouble(p1elo);
                    double elo2 = Double.parseDouble(p2elo);
                    double a = elo1 / 400;
                    double b = elo2 / 400;
                    double rPlayer1 = Math.pow(10, a);
                    double rPlayer2 = Math.pow(10, b);
                    double c = rPlayer1 + rPlayer2;
                    double ePlayer1 = rPlayer1 / c;
                    double ePlayer2 = rPlayer2 / c;
                    double player1newElo;
                    double player2newElo;
                    double d = 1 - ePlayer1;
                    double e = 1 - ePlayer2;
                    double f = 0 - ePlayer1;
                    double g = 0 - ePlayer2;
                    if (matchResult.equalsIgnoreCase("W")) {
                        player1newElo = (elo1 + (k * d));
                        player2newElo = (elo2 + (k * g));
                        System.out.println(MATCH_OUTCOME + (int) player1newElo + "-" + (int) player2newElo);
                        break;
                    } else {
                        player1newElo = (elo1 + (k * f));
                        player2newElo = (elo2 + (k * e));
                        System.out.println(MATCH_OUTCOME + (int) player1newElo + "-" + (int) player2newElo);
                        break;
                    }
                case "2":
                    System.out.println(TOURNAMENT_RESULTS);
                    String tournamentInput = scanner.nextLine();
                    int currentIndex = 0;
                    int nextIndex = tournamentInput.indexOf('-');

                    // Get the competitor's initial Elo
                    String playerEloString = tournamentInput.substring(0, nextIndex);
                    int playerElo = Integer.parseInt(playerEloString);  // Competitor's initial Elo
                    String tournamentResult = "";  // Start the result string

                    while (nextIndex != -1) {
                        currentIndex = nextIndex + 1;

                        String result = tournamentInput.substring(currentIndex, currentIndex + 1);
                        currentIndex++;
                        nextIndex = tournamentInput.indexOf('-', currentIndex);

                        String opponentEloString;
                        if (nextIndex == -1) {
                            opponentEloString = tournamentInput.substring(currentIndex);
                        } else {
                            opponentEloString = tournamentInput.substring(currentIndex, nextIndex);
                        }
                        int opponentElo = Integer.parseInt(opponentEloString);  // Opponent's Elo

                        // Calculate the R values and expected scores
                        double rCompetitor = Math.pow(10, playerElo / 400.0);
                        double rOpponent = Math.pow(10, opponentElo / 400.0);
                        double eCompetitor = rCompetitor / (rOpponent + rCompetitor);
                        double eOpponent = rOpponent / (rOpponent + rCompetitor);

                        // Calculate new Elo values based on the match result
                        int newPlayerElo, newOpponentElo;

                        if (result.equalsIgnoreCase("W")) {
                            newPlayerElo = (int) (playerElo + k * (1 - eCompetitor));  // Competitor wins
                            newOpponentElo = (int) (opponentElo + k * (0 - eOpponent));  // Opponent loses
                        } else {
                            newPlayerElo = (int) (playerElo + k * (0 - eCompetitor));  // Competitor loses
                            newOpponentElo = (int) (opponentElo + k * (1 - eOpponent));  // Opponent wins
                        }

                        // Update the tournament results string and the playerElo for the next iteration
                        tournamentResult += "-" + newOpponentElo;
                        playerElo = newPlayerElo;  // Update the competitor's Elo for the next match
                        opponentElo = newOpponentElo;  // Update the opponent's Elo (if needed for consecutive matches)
                    }
                    String output = playerElo + tournamentResult;
                    System.out.println(TOURNAMENT_OUTCOME + output);  // Print the final results
                    break;

                case "3":
                    boolean validConfirmation = false;  // Use this flag to handle confirmation loop correctly
                    while (!validConfirmation) {
                        System.out.println(CONFIRMATION);
                        String confirmation = scanner.nextLine();
                        if (confirmation.equalsIgnoreCase("y") || confirmation.equalsIgnoreCase("yes")) {
                            System.out.println(THANK_YOU);
                            isTrue = false;  // Exit the main loop
                            validConfirmation = true;  // Exit the confirmation loop
                        } else if (confirmation.equalsIgnoreCase("n") || confirmation.equalsIgnoreCase("no")) {
                            validConfirmation = true;  // Exit the confirmation loop and return to main menu
                        } else {
                            System.out.println(INVALID_INPUT);  // Continue asking for confirmation
                        }
                    }
                    break;
                default:
                    System.out.println(INVALID_INPUT);
            }
        }
    } // End main
} // End class