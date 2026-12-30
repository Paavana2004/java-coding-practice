import java.util.Arrays;

public class CountBestSteps {
    public static void main(String[] args) {
        int array[] = { 8000, 12000, 10500, 9000, 15000 };
        int result[] = getCountofBestSteps(array);
        System.out.println(Arrays.toString(result));
    }

    static int[] getCountofBestSteps(int[] array) {
        int count = 0;
        int bestSteps = array[0];
        for (int i = 0; i < array.length; i++) {
            if (array[i] > 10000) {
                count++;
            }
        }
        for (int i = 0; i < array.length; i++) {
            if (array[i] > bestSteps) {
                bestSteps = array[i];
            }
        }
        return new int[] { count, bestSteps };
    }
}
