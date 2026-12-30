import java.util.Arrays;

public class TwoSumII {
    static int[] twoSum(int[] numbers, int target) {
        int i = 0;
        int j = i + 1;
        while (i < numbers.length && j < numbers.length) {
            int budget = numbers[i] + numbers[j];
            if (budget == target) {
                return new int[] { i + 1, j + 1 };
            } else {
                j++;
            }
            i++;
        }
        return new int[] { -1 };
    }

    public static void main(String[] args) {
        int[] numbers = { 5, 25, 75 };
        int target = 6;

        int[] twoSum = twoSum(numbers, target);
        System.out.println(Arrays.toString(twoSum));
    }
}
