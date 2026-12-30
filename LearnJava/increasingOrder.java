public class increasingOrder {
    public static void main(String[] args) {
        int array[] = { 2, 5, 9, 14 };
        boolean result = increasingOrder(array);
        System.out.println(result);
    }

    static boolean increasingOrder(int array[]) {

        for (int j = 0; j < array.length - 1; j++) {
            if (array[j] > array[j + 1]) {
                return false;
            }
        }

        return true;
    }
}
