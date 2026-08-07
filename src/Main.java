import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        int nbRows = 9;
        int nbColumns = 12;

        String[][] board = Board.initBoard(nbRows, nbColumns);

        Board.drawBoard(board);

        Board.setBombs(board, 9);

        Board.drawBoard(board);

    }
}