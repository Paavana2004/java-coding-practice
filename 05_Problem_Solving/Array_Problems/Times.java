public class Times {
    public static void main(String[] args) {
        int array[] = { 3, -2, -5, 4, 6, -1 };
        int result = getCountofTimesthatSignChanges(array);
        System.out.println(result);
    }

    static int getCountofTimesthatSignChanges(int[] array) {
        int count = 0;
        for (int i = 0; i < array.length - 1; i++) {
            if ((array[i] > 0 && array[i + 1] < 0) || (array[i] < 0 && array[i + 1] > 0)) {
                count++;
            }
        }
        return count;
    }
}
