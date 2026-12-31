import java.util.Arrays;

public class BubbleSort5 {
    public static void main(String[] args) {
        int array[] = { 1, 5, 4, 2, -1, 3, 0 };
        int result[] = bubbleSortAlgorithm(array);
        System.out.println(Arrays.toString(result));
    }

    static int[] bubbleSortAlgorithm(int array[]) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length - 1; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j + 1];
                    array[j + 1] = array[j];
                    array[j] = temp;
                }
            }
        }
        return array;
    }
}
