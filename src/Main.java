import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int nbRows = 9;
        int nbColumns = 12;
        boolean gameOver = false;

        String[][] board = Board.initBoard(nbRows, nbColumns);

        Board.setBombs(board, 9);

        Board.debugMode(board);
        Board.drawBoard(board, gameOver);

        while(!gameOver) {
            int[] coordinates = InputManager.askCoordinates(sc, board.length, board[0].length);

            if (board[coordinates[0]][coordinates[1]].equals("x")) {
                gameOver = true;
                System.out.println("BOOOM !");
            } else {
                int nbBombs = 0;
                for (int i = coordinates[0] - 1; i <= coordinates[0] + 1; i++) {

                    for (int j = coordinates[1] - 1; j <= coordinates[1] + 1; j++) {

                        if (i == coordinates[0] && j == coordinates[1]) {
                            continue;
                        }

                        if (i >= 0 && i < board.length &&
                                j >= 0 && j < board[i].length) {

                            if (board[i][j].equals("x")) {
                                nbBombs++;
                            }
                        }
                    }
                }
                board[coordinates[0]][coordinates[1]] = String.valueOf(nbBombs);
            }

            Board.drawBoard(board, gameOver);
        }

        sc.close();
    }
}