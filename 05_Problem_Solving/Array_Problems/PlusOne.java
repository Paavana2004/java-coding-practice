import java.util.Arrays;

public class PlusOne {
    public static void main(String[] args) {
        int array[] = { 0 };
        int result[] = plusOneProblem(array);
        System.out.println(Arrays.toString(result));
    }

    static int[] plusOneProblem(int array[]) {
        int number = 0;

        for (int i = 0; i < array.length; i++) {
            int digit = array[i];
            number = number * 10 + digit;
        }
        int value = number + 1;
        if (value == 10 && array.length == 1) {
            return new int[] { 1, 0 };
        }
        int index = array.length - 1;
        while (index >= 0) {
            int num = value % 10;
            array[index] = num;
            value = value / 10;
            index--;
        }
        return array;
    }
}
