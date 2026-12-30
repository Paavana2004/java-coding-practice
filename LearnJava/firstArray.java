import java.util.Arrays;

public class firstArray {
    public static void main(String[] args) {
        int array1[] = { 1, 4, 6, 8, 10 };
        int array2[] = { 4, 8, 12 };
        int result[] = getnotPresentArray(array1, array2);
        System.out.println(Arrays.toString(result));

    }

    static int[] getnotPresentArray(int array1[], int array2[]) {
        int count = 0;
        int result[] = new int[count];
        for (int i = 0; i < array1.length; i++) {
            for (int j = 0; j < array2.length; j++) {
                if (array1[i] != array2[j]) {
                    count++;
                    result[i] = array1[i];
                }
            }
        }
        return result;
    }
}
