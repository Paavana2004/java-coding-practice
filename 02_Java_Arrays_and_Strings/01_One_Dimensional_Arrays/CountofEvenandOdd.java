import java.util.Arrays;

public class CountofEvenandOdd {
    public static void main(String[] args) {
        int array[] = { 3, 8, 5, 12, 7 };
        int result[] = countofEvenandOdd(array);
        System.out.println(Arrays.toString(result));
    }

    static int[] countofEvenandOdd(int[] array) {
        int countofEven = 0;
        int countofOdd = 0;
        if (array == null || array.length == 0) {
            return null;
        }
        for (int index = 0; index < array.length; index++) {
            if (array[index] % 2 == 0) {
                countofEven++;
            } else {
                countofOdd++;
            }
        }
        return new int[] { countofOdd, countofEven };
    }
}
