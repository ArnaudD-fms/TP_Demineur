import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Board {

    public static String[][] initBoard(int nbRows, int nbColumns) {
        String[][] board = new String[nbRows][nbColumns];

        for (String[] strings : board) {
            Arrays.fill(strings, Constants.HIDDEN);
        }

        return board;
    }

    public static void setBombs(String[][] board, int nbBombs) {
        List<int[]> availableLocations = new ArrayList<>();

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                availableLocations.add(new int[]{i, j});
            }
        }

        Collections.shuffle(availableLocations);

        for (int i = 0; i < nbBombs; i++) {
            int[] loc = availableLocations.get(i);
            board[loc[0]][loc[1]] = Constants.BOMB;
        }
    }

    public static void drawBoard(String[][] board, boolean gameOver) {

        System.out.print("   ");
        for (int j = 0; j < board[0].length; j++) {
            System.out.printf("%2c", (char) ('A' + j));
        }
        System.out.println();


        for (int i = 0; i < board.length; i++) {
            System.out.printf("%2d ", i + 1);

            for (int j = 0; j < board[i].length; j++) {

                switch (board[i][j]) {
                    case Constants.HIDDEN:
                        System.out.printf("%2s", Constants.HIDDEN);
                        break;
                    case Constants.BOMB:
                        if (gameOver) {
                            System.out.printf("%2s", Constants.BOMB);
                        } else {
                            System.out.printf("%2s", Constants.HIDDEN);
                        }
                        break;
                    case "0":
                        System.out.printf("%2s", Constants.EMPTY);
                        break;
                    default:
                        System.out.printf("%2s", board[i][j]);
                }
            }
            System.out.println();
        }
    }

    public static void debugMode(String[][] board) {

        System.out.print("   ");
        for (int j = 0; j < board[0].length; j++) {
            System.out.printf("%2c", (char) ('A' + j));
        }
        System.out.println();


        for (int i = 0; i < board.length; i++) {
            System.out.printf("%2d ", i + 1);

            for (int j = 0; j < board[i].length; j++) {

                System.out.printf("%2s", board[i][j]);

                }
                System.out.println();
            }
        }
}