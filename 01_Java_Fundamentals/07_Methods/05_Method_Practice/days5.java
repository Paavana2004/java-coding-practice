public class days5 {
    public static void main(String[] args) {
        int array[] = { 30, 35, 32, 40, 38, 45 };
        int result = getCountofHotterDays(array);
        System.out.println(result);
    }

    static int getCountofHotterDays(int array[]) {
        int count = 0;
        for (int i = 1; i < array.length; i++) {
            if (array[i] > array[i - 1]) {
                count++;
            }
        }
        return count;
    }
}
