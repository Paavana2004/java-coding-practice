public class value3 {
    static int sum(int a, int b) {
        System.out.println(a);
        return a + b;
    }

    static int avg(int x, int y) {
        System.out.println(x);
        return sum(x, y);

    }

    public static void main(String[] args) {

        int result = avg(10, 20);
        System.out.println(result);
    }
}
