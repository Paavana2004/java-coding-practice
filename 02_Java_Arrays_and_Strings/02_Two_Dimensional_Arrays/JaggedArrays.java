public class JaggedArrays {
    public static void main(String[] args) {
        int[][] array = new int[3][];
        array[0] = new int[3];
        array[1] = new int[4];
        array[2] = new int[2];
        for (int[] x : array) {
            for (int y : x) {
                System.out.print(y + " ");
            }
            System.out.println();
        }
    }
}
