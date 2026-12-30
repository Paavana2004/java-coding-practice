import java.util.*;

public class GreaterorLesser {
    public static void main(String[] args) {
        int array[] = { 45, 67, 100, 52, 99, 120, 50 };
        int result[] = getNumbersGreaterthan50andLesserthan100(array);
        System.out.println(Arrays.toString(result));
    }

    static int[] getNumbersGreaterthan50andLesserthan100(int array[]) {
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] > 50 && array[i] < 100)
                count++;
        }
        int resultIndex = 0;
        int result[] = new int[count];
        for (int i = 0; i < array.length; i++) {
            if (array[i] > 50 && array[i] < 100) {
                result[resultIndex] = array[i];
                resultIndex++;
            }
        }
        return result;
    }
}
