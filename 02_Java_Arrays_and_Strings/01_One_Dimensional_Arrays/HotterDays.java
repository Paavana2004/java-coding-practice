public class HotterDays {
    public static void main(String[] args) {
        int array[] = { 30, 32, 31, 35, 36, 34, 37 };
        int result = getCountofHotterDaysinaWeek(array);
        System.out.println(result);
    }

    static int getCountofHotterDaysinaWeek(int array[]) {
        int largest = array[0];
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] > largest) {
                largest = array[i];
                count++;
            }
        }
        return count;
    }
}
