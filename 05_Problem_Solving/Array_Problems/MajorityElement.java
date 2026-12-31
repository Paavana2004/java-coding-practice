public class MajorityElement {
    public static void main(String[] args) {
        int val = majorityElement();
        System.out.println(val);
    }

    static int majorityElement() {
        int[] nums = { 4, 4, 2, 4, 3, 4, 4 };
        int maxCount = 0;
        int maxElement = 0;
        int majorElement = 0;
        int n = nums.length / 2;
        for (int i = 0; i < nums.length; i++) {
            boolean isFound = false;
            for (int k = i - 1; k >= 0; k--) {
                if (nums[i] == nums[k]) {
                    isFound = true;
                    break;
                }
            }
            if (isFound) {
                continue;
            }
            int count = 0;
            for (int j = i; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    count++;
                }
            }
            if (maxCount < count) {
                maxCount = count;
                maxElement = nums[i];
            }
            if (maxCount > n) {
                majorElement = maxElement;
            }
        }
        return majorElement;
    }
}