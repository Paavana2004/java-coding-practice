public class MaxProduct {
    static int maxProduct(int[] nums) {
        int maxValue = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            int currentMax = 0;
            for (int j = i + 1; j < nums.length - 1; j++) {
                currentMax = (nums[i] - 1) * (nums[j] - 1);
            }
            if (currentMax > maxValue) {
                maxValue = currentMax;
            }
        }
        return maxValue;
    }

    static int arraySign(int[] nums) {
        long product = 1;
        for (int i = 0; i < nums.length; i++) {
            product = product * nums[i];
        }
        if (product > 0) {
            return 1;
        }
        if (product < 0) {
            return -1;
        }
        return 0;
    }

    public static void main(String[] args) {

        int nums[] = { 41, 65, 14, 80, 20, 10, 55, 58, 24, 56, 28, 86, 96, 10, 3, 84, 4, 41, 13, 32, 42, 43, 83, 78, 82,
                70, 15, -41 };
        /*
         * int answer = maxProduct(nums);
         * System.out.println(answer);
         */

        int num = arraySign(nums);
        System.out.println(num);

    }
}
