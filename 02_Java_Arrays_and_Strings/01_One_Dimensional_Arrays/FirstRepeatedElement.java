import java.util.Arrays;

public class FirstRepeatedElement {
    public static void main(String[] args) {
        FirstRepeatedElement();

        int[] array = intersectionOfTwoArrays();
        System.out.println(Arrays.toString(array));
    }

    static void FirstRepeatedElement() {
        int[] array = { 12, 5, 8, 5, 12, 8 };
        for (int i = 0; i < array.length; i++) {
            for (int k = i - 1; k >= 0; k--) {
                if (array[i] == array[k]) {
                    System.out.println(array[i]);
                    return;
                } else {
                    continue;
                }
            }
        }
    }

    static int[] intersectionOfTwoArrays() {
        int nums1[] = { 4, 9, 5 };
        int nums2[] = { 9, 4, 9, 8, 4 };
        int newArray[] = new int[nums2.length];
        int writeIndex = 0;
        for (int i = 0; i < nums1.length; i++) {
            boolean isFound = false;
            for (int k = i - 1; k >= 0; k--) {
                if (nums1[i] == nums1[k]) {
                    isFound = true;
                    break;
                }
            }
            if (isFound) {
                continue;
            }

            for (int j = 0; j < nums2.length; j++) {
                if (nums1[i] == nums2[j]) {
                    newArray[writeIndex] = nums1[i];
                    writeIndex++;
                    break;
                }
            }
        }
        return Arrays.copyOf(newArray, writeIndex);
    }
}
