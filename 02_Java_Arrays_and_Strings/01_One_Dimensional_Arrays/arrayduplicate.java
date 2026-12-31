public class arrayduplicate {
    static boolean containsDuplicate(int[] nums) {
        int index = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[index] == nums[i]) {
                return true;
            }
            index++;
        }
        return false;
    }

    public static void main(String[] args) {
        int[] nums = { 1, 2, 3, 1 };
        boolean result = containsDuplicate(nums);
        System.out.println(result);
    }
}
