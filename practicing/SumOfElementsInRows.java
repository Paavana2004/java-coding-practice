public class SumOfElementsInRows {
    public static void main(String[] args) {
        int[][] array = { { 1, 2, 3 }, { 5, 6, 7 }, { 8, 9, 10 } };
        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {

                /*
                 * if (i == 0) {
                 * sum = sum + array[i][j];
                 * }
                 */

                if (i == 1) {
                    sum = sum + array[i][j];
                }

                /*
                 * if (i == 2) {
                 * sum = sum + array[i][j];
                 * }
                 */
                /*
                 * if (j == 0) {
                 * sum = sum + array[i][j];
                 * }
                 */

                /*
                 * if (j == 1) {
                 * sum = sum + array[i][j];
                 * }
                 */
                /*
                 * if (j == 2) {
                 * sum = sum + array[i][j];
                 * }
                 */
            }
        }
        System.out.println(sum);
    }
}
