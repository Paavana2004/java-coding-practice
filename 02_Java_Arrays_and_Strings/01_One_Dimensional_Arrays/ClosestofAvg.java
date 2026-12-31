public class ClosestofAvg {
    public static void main(String[] args) {
        int array[] = { 2, 9, 4, 15 };
        int result = getClosestNumbertoAverage(array);
        System.out.println(result);
    }

    static int getClosestNumbertoAverage(int array[]) {
        double sum = 0;
        for (int i = 0; i < array.length; i++) {
            sum += array[i];
        }
        double average = sum / array.length;
        double distance1 = 0;
        int closestNumber = 0;
        double min = array[0];
        for (int i = 0; i < array.length; i++) {
            distance1 = Math.abs(average - array[i]);
            if (distance1 < min) {
                min = distance1;
                closestNumber = array[i];
            }
        }
        return closestNumber;
    }
}
