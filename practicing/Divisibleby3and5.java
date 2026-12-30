public class Divisibleby3and5 {
    public static void main(String[] args) {
        int array[] = { 15, 9, 30, 10, 45, 7 };
        int result = getCountofNumbersdivisibleby3and5(array);
        System.out.println(result);
    }

    static int getCountofNumbersdivisibleby3and5(int array[]) {
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] % 3 == 0 && array[i] % 5 == 0) {
                count++;
            }
        }
        return count;
    }
}
