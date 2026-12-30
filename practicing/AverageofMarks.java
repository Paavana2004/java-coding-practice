public class AverageofMarks {
    public static void main(String[] args) {
        int array[] = { -70, 0, 90, 55 };
        double result = calculateAverageMarksofStudent(array);
        System.out.println(result);
    }

    static double calculateAverageMarksofStudent(int array[]) {
        double sum = 0;
        double average = 0;
        for (int i = 0; i < array.length; i++) {
            sum = sum + array[i];
        }
        average = sum / array.length;
        return average;
    }
}
