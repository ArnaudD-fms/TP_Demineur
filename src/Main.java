import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        int nbRow = 6;
        int nbColumn = 12;

        Scanner sc = new Scanner(System.in);

        int[] coordinates = InputManager.askCoordinates(sc, nbRow, nbColumn);

        System.out.println(Arrays.toString(coordinates));

    }
}