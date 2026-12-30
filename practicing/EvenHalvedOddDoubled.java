import java.util.Arrays;

public class EvenHalvedOddDoubled {
    public static void main(String[] args) {
        int array[] = { 4, 7, 10, 3 };
        int result[] = getEvenHalvedandOddDoubled(array);
        System.out.println(Arrays.toString(result));
    }

    static int[] getEvenHalvedandOddDoubled(int array[]) {
        int result[] = new int[array.length];

        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 0) {
                result[i] = array[i] / 2;
            } else {
                result[i] = array[i] * 2;
            }
        }
        return result;
    }
}
