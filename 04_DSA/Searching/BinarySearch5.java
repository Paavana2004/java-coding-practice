public class BinarySearch5 {
    public static void main(String[] args) {
        int array[] = { 10, 20, 30, 40, 50 };
        int result = binarySearchAlgorithm(array, 20);
        System.out.println(result);
    }

    static int binarySearchAlgorithm(int array[], int target) {
        int leftIndex = 0;
        int rightIndex = array.length - 1;
        for (int i = 0; i < array.length; i++) {
            int midIndex = leftIndex + (rightIndex - leftIndex) / 2;
            if (array[midIndex] > target) {
                rightIndex = midIndex - 1;
            }
            if (array[midIndex] < target) {
                leftIndex = midIndex + 1;
            }
            if (array[midIndex] == target) {
                return midIndex;
            }
        }
        return -1;
    }
}
