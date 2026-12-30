import java.util.Arrays;

public class LargestamongtwoArray {
    public static void main(String[] args) {
        int array1[] = { 4, 9, 2, 7 };
        int array2[] = { 6, 3, 8, 7 };
        int result[] = largsetamongTwoArray(array1, array2);
        System.out.println(Arrays.toString(result));
    }

    static int[] largsetamongTwoArray(int array1[], int array2[]) {
        int result[] = new int[array1.length];
        for (int i = 0; i < array1.length; i++) {
            if (array1[i] > array2[i]) {
                result[i] = array1[i];
            } else {
                result[i] = array2[i];
            }
        }
        return result;
    }
}
