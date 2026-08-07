import java.util.Scanner;

public class InputManager {

    public static int[] askCoordinates(Scanner sc, int nbRows, int nbColumns) {

        int[] coordinates = null;

        while (coordinates == null ) {

            System.out.println("Entrez les coordonnées de la case à découvrir : ");

            String userInput = sc.nextLine().trim().toUpperCase();

            if (!userInput.matches("[A-Z]\\d+")) {
                System.out.println("Format invalide.");
                continue;
            }

            int column = userInput.charAt(0) - 'A';
            int row = Integer.parseInt(userInput.substring(1)) - 1;

            if (row < 0 || row >= nbRows || column < 0 || column >= nbColumns) {
                System.out.println("Coordonnées hors de la grille.");
                continue;
            }

            System.out.println("Coordonnées " + column + " " + row);
            coordinates = new int[]{row, column};
        }
        return coordinates;
    }

}
