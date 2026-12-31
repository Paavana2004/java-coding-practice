import java.util.Arrays;

public class QuickSort {
    public static void main(String[] args) {
        int array[] = { 8, 3, 1, 5, 4, 2 };
        quickSort(array, 0, array.length - 1);
        System.out.println(Arrays.toString(array));
    }

    static void quickSort(int array[], int low, int high) {
        if (low >= high) {
            return;
        }
        int i = low + 1;
        int j = high;
        int pivot = array[low];
        while (i < j) {
            while (i <= high && array[i] <= pivot) {
                i++;
            }
            while (j > low && array[j] > pivot) {
                j--;
            }
            if (i < j) {
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }
        int temp = array[low];
        array[low] = array[j];
        array[j] = temp;
        quickSort(array, low, j - 1);
        quickSort(array, j + 1, high);
    }
}
