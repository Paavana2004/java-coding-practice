import java.util.Arrays;

public class replacing {
    public static void main(String[] args) {
        int array[] = { 5, -3, 8, -1, 0 };
        int[] result = replaceNegativeNumbersbyZero(array);
        System.out.println(Arrays.toString(result));
    }

    static int[] replaceNegativeNumbersbyZero(int array[]) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] < 0) {
                array[i] = 0;
            }
        }
        return array;
    }
}
