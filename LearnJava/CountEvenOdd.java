import java.util.Arrays;

public class CountEvenOdd {
    public static void main(String[] args) {
        int[] array = { 2, 5, 8, 7, 4, 3, 1 };
        int[] result = getCountofEVENandODD(array);
        System.out.println(Arrays.toString(result));
    }

    static int[] getCountofEVENandODD(int array[]) {
        int countofEven = 0;
        int countofOdd = 0;
        for (int index = 0; index < array.length; index++) {
            if (array[index] % 2 == 0) {
                countofEven++;
            } else if (array[index] % 2 != 0) {
                countofOdd++;
            }
        }
        return new int[] { countofEven, countofOdd };
    }
}
