import java.util.Arrays;

public class SelectionSort15 {
    public static void main(String[] args) {
        int array[] = { 5, 3, 2, 1, 4, -1, 7, 6 };
        int result[] = selectionSort(array);
        System.out.println(Arrays.toString(result));
    }

    static int[] selectionSort(int[] array) {

        for (int i = 0; i < array.length; i++) {
            int minValue = array[i];
            int minIndex = i;
            for (int j = i + 1; j < array.length; j++) {
                if (array[j] < minValue) {
                    minValue = array[j];
                    minIndex = j;
                }
            }
            int temp = array[minIndex];
            array[minIndex] = array[i];
            array[i] = temp;
        }
        return array;
    }
}
