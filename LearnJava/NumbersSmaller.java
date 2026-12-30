import java.util.Arrays;

public class NumbersSmaller {
    public static void main(String[] args) {
        int array[] = { 8, 1, 2, 2, 3 };
        int result[] = getCountOfNumbersLesserThanCurrentElement(array);
        System.out.println(Arrays.toString(result));
    }

    static int[] getCountOfNumbersLesserThanCurrentElement(int[] array) {
        int ans[] = new int[array.length];
        int index = 0;
        for (int i = 0; i < array.length; i++) {
            int count = 0;
            int largest = array[i];
            for (int j = 0; j < array.length; j++) {
                if (largest > array[j]) {
                    count++;
                }

            }
            ans[index] = count;
            index++;
        }
        return ans;
    }
}
