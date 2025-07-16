public class Main3 {
    public static void main(String[] args) {
        public static boolean move ( int row, int column, int direction){
            Tile a = Tile[row][column];
            if (direction == 0) {
                Tile b = Tile[row + 1][column];
                if (a.hasPlayer) {
                    if (b.hasPlayer) {
                        return false;
                        deletePlayer(player)
                    } else {
                        if (player.challenge(player2)) {
                            b.setPlayer(player);
                            a.setPlayer(player);
                            return true;
                        }
                        return false;
                    }
                }
            }
            if (direciton == 1) {
                Tile b = Tile[row][column + 1];
                if (a.hasPlayer) {
                    if (b.hasPlayer) {
                        return false;
                        deletePlayer(player)
                    } else {
                        if (player.challenge(player2)) {
                            b.setPlayer(player);
                            a.setPlayer(player);
                            return true;
                        }
                        return false;
                    }
                }
            }
            if (direction == 2) {
                Tile b = Tile[row - 1][column];
                if (a.hasPlayer) {
                    if (b.hasPlayer) {
                        return false;
                        deletePlayer(player)
                    } else {
                        if (player.challenge(player2)) {
                            b.setPlayer(player);
                            a.setPlayer(player);
                            return true;
                        }
                        return false;
                    }
                }
            }
            if (direction == 3) {
                Tile b = Tile[row][column - 1];
                if (a.hasPlayer) {
                    if (b.hasPlayer) {
                        return false;
                        deletePlayer(player)
                    } else {
                        if (player.challenge(player2)) {
                            b.setPlayer(player);
                            a.setPlayer(player);
                            return true;
                        }
                        return false;
                    }
                }
            }
            return false;
        }
    }
}
