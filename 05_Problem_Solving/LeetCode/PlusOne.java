import java.util.Arrays;

public class PlusOne {
    public static int[] plusOne(int[] digits) {
        int sum = 0;
        int reverse = 0;
        for (int i = 0; i < digits.length; i++) {
            int digit = digits[i] % 10;
            reverse = reverse * 10 + digit;
        }

        sum = reverse + 1;
        int actualSum = sum;
        int countOfDigit = 0;
        while (sum > 0) {
            int digit = sum % 10;
            countOfDigit++;
            sum = sum / 10;
        }
        int array[] = new int[countOfDigit];
        int writeIndex = array.length - 1;
        while (writeIndex >= 0) {
            int digit = actualSum % 10;
            array[writeIndex] = digit;
            actualSum = actualSum / 10;
            writeIndex--;
        }
        return array;
    }

    public static void main(String[] args) {
        int[] digits = { 9, 8, 7, 6, 5, 4, 3, 2, 1, 0 };
        int array[] = plusOne(digits);
        System.out.println(Arrays.toString(array));

    }

}