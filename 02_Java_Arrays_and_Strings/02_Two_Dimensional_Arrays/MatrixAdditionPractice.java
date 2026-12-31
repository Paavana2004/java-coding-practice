public class MatrixAdditionPractice {
    public static void main(String[] args) {
        int array[][] = { { 1, 2, 3, 4 }, { 5, 6, 7 }, { 9, 10, 11 } };
        int[][] array1 = { { 1, 0, 0 }, { 0, 1, 0 }, { 0, 0, 1 } };
        int[][] C = new int[3][3];
        /*
         * for (int i = 0; i < array.length; i++) {
         * 
         * for (int j = 0; j < array[0].length; j++) {
         * System.out.print(array[i][j] + " ");
         * }
         * System.out.println();
         * }
         */
        /*
         * for (int x : array1) {
         * System.out.print(x + " ");
         * }
         */
        /*
         * for (int[] x : array) {
         * for (int y : x) {
         * System.out.print(y + " ");
         * }
         * System.out.println();
         * }
         */
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                C[i][j] = array[i][j] + array1[i][j];
            }
        }
        for (int[] x : C) {
            for (int y : x) {
                System.out.print(y + " ");
            }
            System.out.println();
        }
    }
}

