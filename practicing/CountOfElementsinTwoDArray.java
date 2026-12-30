public class CountOfElementsinTwoDArray {
    public static void main(String[] args) {
        int array[][] = { { 1, 2, 3, 5 }, { 4, 5 }, { 7, 8, 9, 5, 8, 9 } };
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                count++;
            }
        }
        System.out.println(count);
    }
}
