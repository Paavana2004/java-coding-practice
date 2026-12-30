public class Cricketruns {
    public static void main(String[] args) {
        int array[] = { 6, 12, 4, 15, 9 };
        int result = cricketRunsforEachNumber(array);
        System.out.println(result);
    }

    static int cricketRunsforEachNumber(int array[]) {
        int largest = array[0];
        int largestIndex = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] > largest) {
                largest = array[i];
                largestIndex = i;
            }

        }
        return largestIndex;

    }
}
