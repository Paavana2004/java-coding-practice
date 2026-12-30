import java.util.Arrays;

public class TwoDArrays15 {
    public static void main(String[] args) {
        int array[][] = { { 1, 0, 1 }, { 0, 0, 1 }, { 1, 1, 0 } };

        int array1[][] = { { 11, 12, 13, 14, 15 }, { 21, 22 }, { 31, 32, 33, 34, 35 },
                { 41, 42, 43, 44, 45 }, { 51, 52, 53, 54, 55 } };
        // printTwoDArray(array1);
        // System.out.println();

        // printParticularRow(array1, 2);
        // System.out.println();
        // printParticularColumn(array1, 3);

        // printDaigonalELeftToRight(array1);

        printDiagonalRightToLeft(array1);
        printDiagonal(array1);
        printLastColumn(array1);

        ConvertZeroToOne(array);
        printTwoDArray(array);
    }

    static void printTwoDArray(int[][] array1) {

        // to get the references of array[0] , array[1] and array[2]

        for (int row = 0; row < array1.length; row++) {

            // take first row then access each value in that row which are stored in column

            for (int column = 0; column < array1[row].length; column++) {
                System.out.print(array1[row][column] + " ");
            }
            System.out.println();
        }
    }

    static void printParticularRow(int[][] array1, int rowNumber) {
        if (array1 == null) {
            return;
        }
        if (rowNumber <= 0 || rowNumber > array1.length) {
            return;
        }
        for (int col = 0; col < array1[rowNumber - 1].length; col++) {
            System.out.print(array1[rowNumber - 1][col] + " ");
        }
    }

    static void printParticularColumn(int[][] array1, int columnNumber) {
        if (array1 == null) {
            return;
        }
        if (columnNumber <= 0) {
            return;
        }
        int columnIndex = columnNumber - 1;

        for (int row = 0; row < array1.length; row++) {
            if (columnNumber > array1[row].length) {
                System.out.println("Invalid column.");
                continue;
            }
            System.out.println(array1[row][columnIndex] + " ");
        }
    }

    static void printDaigonalELeftToRight(int[][] array1) {
        for (int row = 0; row < array1.length; row++) {
            for (int column = 0; column < array1[row].length; column++) {
                if (row == column) {
                    System.out.print(array1[row][column] + "  ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    static void printDiagonalRightToLeft(int array1[][]) {
        for (int row = 0; row < array1.length; row++) {
            for (int col = 0; col < array1[row].length; col++) {
                if (row + col == array1.length - 1) {
                    System.out.print(array1[row][col] + " ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    static void printDiagonal(int[][] array1) {
        for (int row = 0; row < array1.length; row++) {
            for (int col = 0; col < array1[row].length; col++) {
                if (row == col) {
                    System.out.print(array1[row][col] + "  ");
                }
                if (row + col == array1.length - 1) {
                    System.out.print(array1[row][col] + "  ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    static void printLastColumn(int[][] array1) {

        for (int row = 0; row < array1.length; row++) {

            System.out.println(array1[row][array1[row].length - 1]);
        }
    }

    static void ConvertZeroToOne(int[][] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (array[i][j] == 0) {
                    array[i][j] = 1;
                } else {
                    array[i][j] = array[i][j] - 1;
                }
            }
        }
    }
}
