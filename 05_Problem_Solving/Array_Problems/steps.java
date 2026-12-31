import java.util.Arrays;

public class steps {
    public static void main(String[] args) {
        int array[] = { 8000, 12000, 10500, 9000, 15000 };
        int[] result = getDailyStepscount(array);
        System.out.println(Arrays.toString(result));
    }

    static int[] getDailyStepscount(int array[]) {
        int count = 0;
        int days = array[0];
        for (int i = 0; i < array.length; i++) {
            if (array[i] > 10000) {
                count++;
            }
            if (array[i] > days) {
                days = array[i];
            }
        }
        return new int[] { count, days };
    }
}
