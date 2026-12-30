import java.util.Arrays;

public class NegativeReplaced {
    public static void main(String[] args) {
        int array[] = { 5, -3, 8, -1, 0 };
        int result[] = replaceNegativeNumbersby0(array);
        System.out.println(Arrays.toString(result));
    }

    static int[] replaceNegativeNumbersby0(int array[]) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] < 0) {
                array[i] = 0;

            }
        }
        return array;
    }
}
