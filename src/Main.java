import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        int nbBombs = 9;
        int nbRows = 9;
        int nbColumns = 12;
        boolean gameOver = false;

        int squaresToReveal = nbRows * nbColumns - nbBombs;
        int revealedSquares = 0;

        String[][] board = Board.initBoard(nbRows, nbColumns);

        Board.setBombs(board, 9);
        Board.debugMode(board);
        Board.drawBoard(board, gameOver);

        while(!gameOver) {
            int[] coordinates = InputManager.askCoordinates(sc, board.length, board[0].length);

            if (board[coordinates[0]][coordinates[1]].equals(Constants.BOMB)) {
                gameOver = true;
                System.out.println("BOOOM !");
            } else {
                checkBombsAllAround(coordinates, board);
                if (board[coordinates[0]][coordinates[1]].equals(Constants.HIDDEN)) revealedSquares++;
            }

            if (revealedSquares == squaresToReveal) gameOver = true;

            Board.drawBoard(board, gameOver);
        }

        sc.close();
    }

    private static void checkBombsAllAround(int[] coordinates, String[][] board) {
        int bombsAllAround = 0;
        for (int i = coordinates[0] - 1; i <= coordinates[0] + 1; i++) {

            for (int j = coordinates[1] - 1; j <= coordinates[1] + 1; j++) {

                if (i == coordinates[0] && j == coordinates[1]) {
                    continue;
                }

                if (i >= 0 && i < board.length &&
                        j >= 0 && j < board[i].length) {

                    if (board[i][j].equals(Constants.BOMB)) {
                        bombsAllAround++;
                    }
                }
            }
        }
        board[coordinates[0]][coordinates[1]] = String.valueOf(bombsAllAround);
    }
}