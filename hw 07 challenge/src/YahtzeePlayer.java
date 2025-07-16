/**
 * HW-07 -- CreateNewUser
 * <p>
 * This program takes in input from System.in
 * performs string manipulation and returns a user String
 *
 * @author Aneesh Krishna Parthasarathy, L04
 * @version Oct 7, 2024
 */
public class YahtzeePlayer {
    private int[][] rollResults;
    //	The roll results for the player.
    private int total;
    // 	The total number of points scored by the player in the game.
    private int fourOfAKindTotal;
    // The integer value corresponding to the points the player earned from scoring a Four of a Kind.
    private boolean fullHouse;
    // The boolean value corresponding to whether or not the player rolled a Full House in the game.
    private boolean largeStraight;
    // The boolean value corresponding to whether or not the player rolled a Large Straight in the game.
    private boolean yahtzee;
    // The boolean value corresponding to whether or not the player rolled a Yahtzee in the game.

    public YahtzeePlayer(int[][] rollResults) {
        this.rollResults = rollResults;
        this.total = 0;
        this.fourOfAKindTotal = 0;
        this.fullHouse = false;
        this.largeStraight = false;
        this.yahtzee = false;
    }

    public boolean hasFullHouse() {
        return fullHouse;
    }

    public boolean hasLargeStraight() {
        return largeStraight;
    }

    public boolean hasYahtzee() {
        return yahtzee;
    }

    public int getFourOfAKindTotal() {
        return fourOfAKindTotal;
    }

    public int getTotal() {
        return total;
    }

    public void checkFourOfAKind() {
        for (int i = 0; i < rollResults.length; i++) {
            int count1 = 0;
            int count2 = 0;
            int count3 = 0;
            int count4 = 0;
            int count5 = 0;
            int count6 = 0;
            for (int j = 0; j < rollResults[i].length; j++) {
                if (rollResults[i][j] == 1) {
                    count1++;
                } else if (rollResults[i][j] == 2) {
                    count2++;
                } else if (rollResults[i][j] == 3) {
                    count3++;
                } else if (rollResults[i][j] == 4) {
                    count4++;
                } else if (rollResults[i][j] == 5) {
                    count5++;
                } else {
                    count6++;
                }
            }
            if ((count1 == 4 || count2 == 4 || count3 == 4 || count4 == 4 || count5 == 4 || count6 == 4)
                    && fourOfAKindTotal == 0) {
                for (int k = 0; k < rollResults[i].length; k++) {
                    fourOfAKindTotal += rollResults[i][k];
                }
                return;
            }
        }
    }

    public void checkFullHouse() {
        int count1 = 0;
        int count2 = 0;
        int count3 = 0;
        int count4 = 0;
        int count5 = 0;
        int count6 = 0;
        for (int i = 0; i < rollResults.length; i++) {
            for (int j = 0; j < rollResults[i].length; j++) {
                if (rollResults[i][j] == 1) {
                    count1++;
                } else if (rollResults[i][j] == 2) {
                    count2++;
                } else if (rollResults[i][j] == 3) {
                    count3++;
                } else if (rollResults[i][j] == 4) {
                    count4++;
                } else if (rollResults[i][j] == 5) {
                    count5++;
                } else {
                    count6++;
                }
            }
            if ((count1 == 3 || count2 == 3 || count3 == 3 || count4 == 3 || count5 == 3 || count6 == 3) &&
                    (count1 == 2 || count2 == 2 || count3 == 2 || count4 == 2 || count5 == 2 || count6 == 2)) {
                fullHouse = true;
            } else {
                count1 = 0;
                count2 = 0;
                count3 = 0;
                count4 = 0;
                count5 = 0;
                count6 = 0;
            }
        }
    }

    public void checkLargeStraight() {
        int ascending = 0;
        for (int i = 0; i < rollResults.length; i++) {
            for (int j = 1; j < rollResults[i].length; j++) {
                if (rollResults[i][j] == 1 + rollResults[i][j - 1]) {
                    ascending++;
                }
            }
            if (ascending == 4) {
                largeStraight = true;
            } else {
                ascending = 0;
            }
        }
    }

    public void checkYahtzee() {
        int count1 = 0;
        int count2 = 0;
        int count3 = 0;
        int count4 = 0;
        int count5 = 0;
        int count6 = 0;
        for (int i = 0; i < rollResults.length; i++) {
            for (int j = 0; j < rollResults[i].length; j++) {
                if (rollResults[i][j] == 1) {
                    count1++;
                } else if (rollResults[i][j] == 2) {
                    count2++;
                } else if (rollResults[i][j] == 3) {
                    count3++;
                } else if (rollResults[i][j] == 4) {
                    count4++;
                } else if (rollResults[i][j] == 5) {
                    count5++;
                } else {
                    count6++;
                }
            }
            if (count1 == 5 || count2 == 5 || count3 == 5 || count4 == 5 || count5 == 5 || count6 == 5) {
                yahtzee = true;
            } else {
                count1 = 0;
                count2 = 0;
                count3 = 0;
                count4 = 0;
                count5 = 0;
                count6 = 0;
            }
        }
    }

    public void calculateTotal() {
        if (fourOfAKindTotal != 0) {
            total += fourOfAKindTotal;
        }
        if (fullHouse) {
            total += 25;
        }
        if (largeStraight) {
            total += 40;
        }
        if (yahtzee) {
            total += 50;
        }
    }
}
