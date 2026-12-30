public class MaximumDifference {
    public static void main(String[] args) {
        int nums[] = { 9, 4, 3, 2 };

        int num1 = maximumDifference(nums);
        System.out.println(num1);

        int num = 121;
        int answer = countDigits(num);
        System.out.println(answer);
    }

    static int maximumDifference(int[] nums) {
        int maxDiff = -1;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                int currentDiff = 0;
                if (nums[i] < nums[j]) {
                    currentDiff = nums[j] - nums[i];
                    if (maxDiff < currentDiff) {
                        maxDiff = currentDiff;
                    }
                }
            }
        }
        return maxDiff;
    }

    static int countDigits(int num) {
        int count = 0;
        int val = num;
        while (val > 0) {
            int digit = val % 10;
            if (num % digit == 0) {
                count++;
            }
            val = val / 10;
        }
        return count;
    }
}
