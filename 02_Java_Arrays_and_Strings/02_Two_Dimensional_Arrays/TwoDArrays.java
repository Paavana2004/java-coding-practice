public class TwoDArrays {
    public static void main(String[] args) {
        int array[][] = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        for (int i = 0; i < array.length; i++) {
            System.out.println();
            for (int j = 0; j < array[0].length; j++) {
                if (i == 0) {
                    System.out.print(array[i][j] + " ");
                }

                if (i == 1) {
                    System.out.print(array[i][j] + " ");
                }

                if (i == 2) {
                    System.out.print(array[i][j] + " ");
                }
            }
        }
    }

}
