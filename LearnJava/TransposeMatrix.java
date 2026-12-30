public class TransposeMatrix {
    public static void main(String[] args) {
        int array[][] = { { 2, 4, -1 }, { -10, 5, 11 }, { 18, -7, 6 } };
        int result[][] = new int[array.length][array[0].length];
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {

                /*
                 * int temp = array[row][col];
                 * array[row][col] = array[col][row];
                 * array[col][row] = temp;
                 * System.out.print(array[row][col] + " ");
                 */
                result[row][col] = array[col][row];
                result[col][row] = array[row][col];
                System.out.print(result[row][col] + " ");

            }
            System.out.println();
        }
    }
}
