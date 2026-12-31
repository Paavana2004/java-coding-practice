import java.util.*;

public class SumofArrayElementDigit {
    public static void main(String[] args) {
        int array[] = { 123, 45, 9 };
        int result[] = getSumofeachArrayElement(array);
        System.out.println(Arrays.toString(result));
    }

    static int[] getSumofeachArrayElement(int array[]) {

        int result[] = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            int sum = 0;
            while (array[i] > 0) {
                int digit = array[i] % 10;
                array[i] = array[i] / 10;
                sum = sum + digit;
            }
            result[i] = sum;
        }
        return result;
    }
}
