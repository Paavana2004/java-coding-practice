import java.util.Arrays;

public class Truncate {
    public static void main(String[] args) {
        String s = "Hello how are you Contestant";
        String sent = truncating(s, 2);
        System.out.println(sent);
        int nums[] = { 1, 15, 6, 3 };
        int value = differenceOfSum(nums);
        System.out.println(value);
    }

    static String truncating(String s, int k) {
        String[] array = s.split(" ");
        StringBuilder newString = new StringBuilder();
        for (int i = 0; i < array.length; i++) {
            if (i == k) {
                break;
            } else {
                newString.append(array[i] + " ");
            }
        }
        return newString.toString().trim();
    }

    static int differenceOfSum(int[] nums) {
        int elementSum = 0;
        int digitSum = 0;
        for (int i = 0; i < nums.length; i++) {
            elementSum = nums[i] + elementSum;
            while (nums[i] > 0) {
                int value = nums[i] % 10;
                digitSum = value + digitSum;
                nums[i] = nums[i] / 10;
            }
        }
        int difference = elementSum - digitSum;
        return difference;
    }
}
