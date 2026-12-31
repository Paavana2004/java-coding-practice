public class TwoDArrays2 {
    public static void main(String[] args) {
        int array[][] = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        for (int i = 0; i < array.length; i++) {
            System.out.println();
            for (int j = 0; j < array[i].length; j++) {
                if (j == 0) {
                    System.out.print(array[i][j] + " ");
                }
                if (j == 1) {
                    System.out.print(array[i][j] + " ");
                }
                if (j == 2) {
                    System.out.print(array[i][j] + " ");
                }
            }
        }
    }
}
