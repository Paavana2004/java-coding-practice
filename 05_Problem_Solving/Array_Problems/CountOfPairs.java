import java.util.Arrays;

public class CountOfPairs {

    public static void main(String[] args) {
        // int nums[] = { 1, 2, 3, 1, 1, 3 };
        /*
         * int count = numIdenticalPairs(nums);
         * System.out.println(count);
         */
        /*
         * int single = singleNumber();
         * System.out.println(single);
         */
        int array[] = { 4, 2, 1, 5, 3 };
        int reult[] = insertionSort(array);
        System.out.println(Arrays.toString(reult));
    }

    static int numIdenticalPairs(int[] nums) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    count++;
                }
            }
        }
        return count;
    }

    static int singleNumber() {
        int nums[] = { 4, 1, 2, 1, 2 };
        int singleNumber = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] != nums[j]) {
                    break;
                }
            }
            singleNumber = nums[i];
        }
        return singleNumber;
    }

    static int[] insertionSort(int[] array) {
        for (int i = 1; i < array.length; i++) {
            int key = array[i];
            int j = i - 1;
            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
        return array;
    }
}