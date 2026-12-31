public class countevens {
    public static void main(String[] args) {
        int result = show(24, 43, 56, 87, 98, 2, 5);
        System.out.println(result);
    }

    static int show(int... array) {
        int count = 0;
        for (int x : array) {
            if (x % 2 == 0) {
                count++;
            }
        }
        return count;
    }
}
