import java.util.Arrays;

public class StringArray {
    static int finalValueAfterOperations(String[] operations) {
        int[] array = new int[operations.length];
        int value = 0;
        for (int i = 0; i < operations.length; i++) {
            if (operations[i] == "--X" || operations[i] == "X--") {
                array[i] = -1;

            } else {
                array[i] = 1;
            }
        }
        // System.out.println(Arrays.toString(array));

        for (int i = 0; i < array.length; i++) {
            value = value + array[i];
        }
        return value;
    }

    static int[] getSneakyNumbers(int[] nums) {
        int[] digit = new int[2];
        int frequency[] = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            int index = nums[i];
            frequency[index]++;
        }
        System.out.println(Arrays.toString(frequency));
        int write = 0;
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] == 2) {
                digit[write] = i;
                write++;
            }
        }
        return digit;
    }

    public static void main(String[] args) {
        /*
         * String[] operations = { "--X", "X++", "X++" };
         * int value = finalValueAfterOperations(operations);
         * System.out.println(value);
         * 
         * int[] nums = { 0, 1, 1, 0 };
         * int[] array = getSneakyNumbers(nums);
         * System.out.println(Arrays.toString(array));
         * 
         * String name = "PaaVana vindhya";
         * String result = "";
         * String[] array1 = name.split(" ");
         * 
         * System.out.println(Arrays.toString(array1));
         * for (int i = 0; i < array.length; i++) {
         * result = result + array[i];
         * System.out.println(result);
         * }
         */
        int nums[] = { 10 };
        int value1 = sumOfUnique(nums);
        System.out.println(value1);
    }

    static int sumOfUnique(int[] nums) {
        int sum = 0;
        int frequency[] = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            int index = nums[i];
            frequency[index]++;
        }
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] == 1) {
                sum = sum + i;
            }
        }
        return sum;
    }
}
