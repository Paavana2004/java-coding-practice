import java.util.Arrays;

public class MergeSort {

    public static void main(String[] args) {
        int[] array = { 10, 4, 8, 5, 6, 3, 7, 2, 1 };

        mergeSort1(array, 0, array.length - 1);
        System.out.println(Arrays.toString(array));

    }

    static void mergeSort1(int[] array, int l, int h) {
        if (l >= h) {
            return;
        }
        int mid = l + (h - l) / 2;
        mergeSort1(array, l, mid);
        mergeSort1(array, mid + 1, h);
        mergeSort2(array, l, mid, h);
    }

    static void mergeSort2(int[] array, int l, int mid, int h) {
        int temp[] = new int[h - l + 1];
        int i = l;
        int j = mid + 1;
        int k = 0;
        while (i <= mid && j <= h) {
            if (array[i] <= array[j]) {
                temp[k] = array[i];
                i++;
            } else {
                temp[k] = array[j];
                j++;
            }
            k++;
        }
        while (i <= mid) {
            temp[k] = array[i];
            i++;
            k++;
        }
        while (j <= h) {
            temp[k] = array[j];
            j++;
            k++;
        }
        for (int x = 0; x < temp.length; x++) {
            array[l + x] = temp[x];
        }
    }
}