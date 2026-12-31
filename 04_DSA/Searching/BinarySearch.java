public class BinarySearch {
    public static void main(String[] args) {
        int array[] = { 10, 20, 30, 40, 50, 60 };
        int result = binarySearch(array, 40);
        System.out.println(result);
    }

    static int binarySearch(int[] array, int target) {

        if (array == null || array.length == 0) {
            return -1;
        }

        int leftIndex = 0;
        int rightIndex = array.length - 1;
        int midIndex = 0;
        while (leftIndex <= rightIndex) {
            midIndex = leftIndex + (rightIndex - leftIndex) / 2;
            if (array[midIndex] == target) {
                return midIndex;
            } else if (array[midIndex] > target) {
                rightIndex = midIndex - 1;

            } else if (array[midIndex] < target) {
                leftIndex = midIndex + 1;

            }
        }
        return -1;

    }
}
