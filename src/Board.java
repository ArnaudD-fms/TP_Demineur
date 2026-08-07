public class Board {

    public static void drawBoard(int nbRows, int nbColumns) {
        for (int i = 0; i < nbRows; i++) {

            for (int j = 0; j < nbColumns; j++) {

                System.out.print(" . ");
            }
            System.out.println();
        }
    }
}