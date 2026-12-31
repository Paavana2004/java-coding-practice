import java.util.Arrays;

public class SelectionSort {
    public static void main(String[] args) {
        int array[] = { 9, 2, 16, 6, 13 };
        System.out.println("Array before Sorting: ");
        System.out.println(Arrays.toString(array));

        System.out.println();

        int result[] = selectionSort(array);
        System.out.println("Array after Sorting: ");
        System.out.println(Arrays.toString(result));
    }

    static int[] selectionSort(int[] array) {
        if (array == null || array.length == 0) {
            return null;
        }
        for (int i = 0; i < array.length - 1; i++) {
            int minValue = array[i];
            int minIndex = i;
            for (int j = i + 1; j < array.length; j++) {
                if (minValue > array[j]) {
                    minValue = array[j];
                    minIndex = j;
                }
            }
            int temp = array[i];
            array[i] = array[minIndex];
            array[minIndex] = temp;
        }
        return array;
    }
}
