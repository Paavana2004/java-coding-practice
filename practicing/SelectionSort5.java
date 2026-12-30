import java.util.Arrays;

public class SelectionSort5 {
    public static void main(String[] args) {
        int array[] = { 4, 1, 3, 5, 2 };
        int result[] = selectionSort(array);
        System.out.println(Arrays.toString(result));
    }

    static int[] selectionSort(int array[]) {
        for (int i = 0; i < array.length; i++) {
            int minIndex = i;
            for (int j = i + 1; j < array.length; j++) {
                if (array[minIndex] > array[j]) {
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
