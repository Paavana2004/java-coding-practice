public class ClosestofAverage {
    public static void main(String[] args) {
        int array[] = { 2, 9, 4, 15 };
        int result = findClosestofAverage(array);
        System.out.println(result);
    }

    static int findClosestofAverage(int array[]) {
        double sum = 0;
        double average = 0;
        for (int i = 0; i < array.length; i++) {
            sum = sum + array[i];
        }
        average = sum / array.length;
        double difference = 0;
        int min = array[0];
        double minDifference = Math.abs(average - array[0]);
        for (int i = 0; i < array.length; i++) {
            difference = Math.abs(average - array[i]);
            if (difference < minDifference) {
                minDifference = difference;
                min = array[i];
            }
        }
        return min;
    }
}
