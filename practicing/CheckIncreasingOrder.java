public class CheckIncreasingOrder {
    public static void main(String[] args) {
        int array[] = { 2, 5, 9, 14 };
        boolean result = isArrayinIncreasingOrder(array);
        System.out.println(result);
    }

    static boolean isArrayinIncreasingOrder(int array[]) {
        for (int i = 0; i < array.length - 1; i++) {
            if (array[i] > array[i + 1]) {
                return false;
            }
        }
        return true;
    }
}
