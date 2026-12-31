import java.util.Arrays;

public class SelectionSortPractice {
    public static void main(String[] args) {
        int array[] = { 5, 3, 2, 4, 1 };
        int result[] = selectionSort(array);
        System.out.println(Arrays.toString(result));
    }

    static int[] selectionSort(int[] array) {
        for (int i = 0; i < array.length; i++) {
            int smallest = i;
            for (int j = i + 1; j < array.length; j++) {
                if (array[smallest] > array[j]) {
                    smallest = j;
                }
            }
            int temp = array[smallest];
            array[smallest] = array[i];
            array[i] = temp;
        }
        return array;
    }
}

