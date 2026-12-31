import java.util.Arrays;

public class InsertonSort15 {
    public static void main(String[] args) {
        int array[] = { 5, 2, 4, 3, 1 };
        int result[] = insertionSort(array);
        System.out.println(Arrays.toString(result));
    }

    static int[] insertionSort(int[] array) {
        for (int i = 1; i < array.length; i++) {
            int key = array[i];
            int j = i - 1;
            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
        return array;
    }
}
