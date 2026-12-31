import java.util.Arrays;

public class ReplaceInPalce {
    public static void main(String[] args) {
        int array[] = { 10, 4, 15, 21, 7 };
        int result[] = replaceArrayInPlace(array);
        System.out.println(Arrays.toString(result));
    }

    static int[] replaceArrayInPlace(int[] array) {
        int index = 0;
        for (int i = array.length - 1; i >= 0; i--) {
            array[index] = array[i];
            index++;
        }
        return array;
    }
}