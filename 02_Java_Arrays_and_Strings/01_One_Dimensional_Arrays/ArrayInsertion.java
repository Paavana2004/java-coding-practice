import java.util.Arrays;

public class ArrayInsertion {
    public static void main(String[] args) {
        int array[] = { 10, 20, 30, 40, 50, 0, 0 };
        int[] result = insertAtBeginning(array);
        System.out.println(Arrays.toString(result));
    }

    static int[] insertAtBeginning(int[] array) {
        int i = array.length - 1;
        while (i - 1 >= 0) {
            array[i] = array[i - 1];
            i--;
        }
        array[0] = 5;
        return array;
    }
}
