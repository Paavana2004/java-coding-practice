public class CountofEven4 {
    public static void main(String[] args) {
        int array[] = { 1, 2, 3, 4, 5 };

        int result = getCountofEven(array);
        System.out.println(result);
    }

    static int getCountofEven(int array[]) {
        if (array == null || array.length == 0) {
            return -1;
        }
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 0) {
                count++;
            }
        }
        return count;
    }
}
