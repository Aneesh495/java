import java.util.Scanner;

public class ChessElo3 {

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
        double k = 25;
        System.out.println(WELCOME_MESSAGE);

        while (isTrue) {
            System.out.println(MAIN_MENU);
            String selection = scanner.nextLine();

            switch (selection) {
                case "1":
                    System.out.println(SINGLE_MATCH);
                    String singleMatch = scanner.nextLine().trim();

                    // Validation to check input format
                    if (!singleMatch.matches("\\d{3,4}-[WL]\\d{3,4}")) {
                        System.out.println(INVALID_INPUT);
                        break;
                    }

                    int hyphenCharAt = singleMatch.indexOf('-');
                    String p1elo = singleMatch.substring(0, hyphenCharAt);
                    String matchResult = singleMatch.substring(hyphenCharAt + 1, hyphenCharAt + 2);  // W or L
                    String p2elo = singleMatch.substring(hyphenCharAt + 2);  // Second player's Elo

                    double elo1 = Double.parseDouble(p1elo);
                    double elo2 = Double.parseDouble(p2elo);

                    // Calculate expected scores
                    double rPlayer1 = Math.pow(10, elo1 / 400);
                    double rPlayer2 = Math.pow(10, elo2 / 400);
                    double ePlayer1 = rPlayer1 / (rPlayer1 + rPlayer2);
                    double ePlayer2 = rPlayer2 / (rPlayer1 + rPlayer2);

                    double player1newElo, player2newElo;

                    if (matchResult.equalsIgnoreCase("W")) {
                        // Player 1 wins
                        player1newElo = elo1 + k * (1 - ePlayer1);
                        player2newElo = elo2 + k * (0 - ePlayer2);
                    } else {
                        // Player 1 loses
                        player1newElo = elo1 + k * (0 - ePlayer1);
                        player2newElo = elo2 + k * (1 - ePlayer2);
                    }

                    // Output match result
                    System.out.println(MATCH_OUTCOME + (int) player1newElo + "-" + (int) player2newElo);
                    break;

                case "2":
                    System.out.println(TOURNAMENT_RESULTS);
                    String tournamentInput = scanner.nextLine().trim();

                    if (!tournamentInput.matches("\\d{3,4}(-[WL]\\d{3,4})+")) {
                        System.out.println(INVALID_INPUT);
                        break;
                    }

                    int currentIndex = 0;
                    int nextIndex = tournamentInput.indexOf('-');
                    String playerEloString = tournamentInput.substring(0, nextIndex);
                    int playerElo = Integer.parseInt(playerEloString);
                    String tournamentResult = TOURNAMENT_OUTCOME + playerElo;

                    while (nextIndex != -1) {
                        currentIndex = nextIndex + 1;

                        String result = tournamentInput.substring(currentIndex, currentIndex + 1);  // W or L
                        currentIndex++;
                        nextIndex = tournamentInput.indexOf('-', currentIndex);

                        String opponentEloString;
                        if (nextIndex == -1) {
                            opponentEloString = tournamentInput.substring(currentIndex);
                        } else {
                            opponentEloString = tournamentInput.substring(currentIndex, nextIndex);
                        }

                        int opponentElo = Integer.parseInt(opponentEloString);

                        double rCompetitor = Math.pow(10, playerElo / 400.0);
                        double rOpponent = Math.pow(10, opponentElo / 400.0);
                        double eCompetitor = rCompetitor / (rOpponent + rCompetitor);
                        double eOpponent = rOpponent / (rOpponent + rCompetitor);

                        int newPlayerElo, newOpponentElo;

                        // Truncate Elo values after each match
                        if (result.equalsIgnoreCase("W")) {
                            newPlayerElo = (int) (playerElo + k * (1 - eCompetitor));
                            newOpponentElo = (int) (opponentElo + k * (0 - eOpponent));
                        } else {
                            newPlayerElo = (int) (playerElo + k * (0 - eCompetitor));
                            newOpponentElo = (int) (opponentElo + k * (1 - eOpponent));
                        }

                        tournamentResult += "-" + newOpponentElo;
                        playerElo = newPlayerElo;
                    }

                    System.out.println(tournamentResult);
                    break;

                case "3":
                    boolean validConfirmation = false;
                    while (!validConfirmation) {
                        System.out.println(CONFIRMATION);
                        String confirmation = scanner.nextLine().trim().toLowerCase();
                        if (confirmation.equals("y") || confirmation.equals("yes")) {
                            System.out.println(THANK_YOU);
                            isTrue = false;
                            validConfirmation = true;
                        } else if (confirmation.equals("n") || confirmation.equals("no")) {
                            validConfirmation = true;
                        } else {
                            System.out.println(INVALID_INPUT);
                        }
                    }
                    break;

                default:
                    System.out.println(INVALID_INPUT);
            }
        }
        scanner.close();
    }
}
