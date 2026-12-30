import java.util.Arrays;

public class AverageofArrays {
    public static void main(String[] args) {
        int array1[] = { 10, 20, 30 };
        int array2[] = { 5, 15 };
        int array3[] = { 8, 8, 8, 8 };
        int result[] = getAverageofArrays(array1, array2, array3);
        System.out.println(Arrays.toString(result));
    }

    static int[] getAverageofArrays(int array1[], int array2[], int array3[]) {
        int sum1 = 0;
        int sum2 = 0;
        int sum3 = 0;
        int average1 = 0;
        int average2 = 0;
        int average3 = 0;

        for (int i = 0; i < array1.length; i++) {
            sum1 = sum1 + array1[i];
            average1 = sum1 / array1.length;
        }
        for (int j = 0; j < array2.length; j++) {
            sum2 = sum2 + array2[j];
            average2 = sum2 / array2.length;
        }
        for (int k = 0; k < array3.length; k++) {
            sum3 = sum3 + array3[k];
            average3 = sum3 / array3.length;
        }
        return new int[] { average1, average2, average3 };
    }
}
