//Question 5:
public class Main3 {
    public static void main(String[] args) {
        public static boolean move() {
            if(row < 0 || row >= board.length || column < 0 || column >= board[row].length) {
                return false;
            }
            Tile location = board[row][column];
            Player mover;
            if(location.hasPlayer()) {
                omver = location.deleterPlayer();
            } else {
                return false;
            }
            Tile destination;
            switch (direction) {
                case 0 ->
                    if (row - 1 < 0) {
                        return false;
                    }
                    destination = board[row - 1][column];
                    case 1 ->
                        if(column + 1 >= board[row].length) {
                            return false;
                        }
                        destination = board[row][colummn + 1];
                        case 2 ->
                            if (row + 1 >= board.length) {
                                return false
                            }
                            destination = board[row +1][column];
                            case 3 ->
                                if (column - 1 < 0) {
                                    return false;
                                }
                                destination = board[row][column -1];
                                default -> {return false;}
            }
            if (destionation.hasPlayer()) {
                Player opponent = destination. deletePlayer();
                Player winner = mover.challenge(opponent);
                if(winner.equals(mover)) {
                    destination.setPlayer(mover);
                    return true;
                } else {
                    destination.setPlayer(opponent);
                    return false;
                }
            } else {
                destionation.setPlayer(mover);
                return true;
            }
        }
    }
}
