import java.util.Arrays;

public class InsertionSort {
    public static void main(String[] args) {
        int array[] = { 8, 7, 6, 5, 4 };
        int[] result = insertionSort(array);
        System.out.println(Arrays.toString(result));
    }

    static int[] insertionSort(int array[]) {
        for (int k = 1; k < array.length; k++) {
            int key = array[k];
            int l = k - 1;
            while (l >= 0 && array[l] > key) {
                array[l + 1] = array[l];
                l--;
            }
            array[l + 1] = key;
        }
        return array;
    }
}
