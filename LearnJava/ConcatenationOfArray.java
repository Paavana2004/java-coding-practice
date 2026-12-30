import java.util.*;

public class ConcatenationOfArray {
    public static void main(String[] args) {
        int array[] = { 1, 2, 1, 1, 3, 2, 1 };
        int result[] = concatenateArrays(array);
        System.out.println(Arrays.toString(result));
    }

    static int[] concatenateArrays(int[] array) {
        int ans[] = new int[array.length * 2];
        for (int i = 0; i < array.length; i++) {
            ans[i] = array[i];
            ans[i + array.length] = array[i];
        }
        return ans;
    }
}
