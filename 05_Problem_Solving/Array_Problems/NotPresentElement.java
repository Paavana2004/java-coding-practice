import java.util.*;

public class NotPresentElement {
    public static void main(String[] args) {
        int array1[] = { 1, 4, 6, 8, 10 };
        int array2[] = { 4, 6, 12 };
        int result[] = getThelementsWhichareNotPresentInArray(array1, array2);
        System.out.println(Arrays.toString(result));
    }

    static int[] getThelementsWhichareNotPresentInArray(int array1[], int array2[]) {
        int result[] = new int[array1.length];
        int count = 0;
        for (int i = 0; i < array1.length; i++) {
            boolean found = false;
            for (int j = 0; j < array2.length; j++) {
                if (array1[i] == array2[j]) {
                    found = true;
                    break;
                }
            }
            if (found == false) {
                result[count] = array1[i];
                count++;
            }
        }
        return Arrays.copyOf(result, count);
    }
}
