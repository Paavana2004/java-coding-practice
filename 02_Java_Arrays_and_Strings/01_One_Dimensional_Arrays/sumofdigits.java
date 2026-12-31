import java.util.Arrays;

public class sumofdigits {
    public static void main(String[] args) {
        int array[] = { 123, 45, 9 };
        int array1[] = sumofDigits(array);
        System.out.println(Arrays.toString(array1));
    }

    static int[] sumofDigits(int array[]) {
        int result[] = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            int number = array[i];
            int sum = 0;
            while (number > 0) {
                int digit = number % 10;
                number = number / 10;
                sum = sum + digit;
            }
            result[i] = sum;
        }
        return result;
    }
}
