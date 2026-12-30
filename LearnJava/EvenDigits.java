public class EvenDigits {
    public static void main(String[] args) {
        int nums[] = { 12, 345, 2, 6, 7896 };
        int result = findNumbers(nums);
        System.out.println(result);
    }

    public static int findNumbers(int[] nums) {
        int countOfEven = 0;
        for (int i = 0; i < nums.length; i++) {
            int count = 0;
            while (nums[i] > 0) {
                nums[i] = nums[i] / 10;
                count++;
            }
            if (count % 2 == 0) {
                countOfEven++;
            }
        }
        return countOfEven;
    }

}
