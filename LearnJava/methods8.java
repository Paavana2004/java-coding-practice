public class methods8 {
    // static
    void maxofThree(int a, int b, int c) {
        if ((a > b) && (a > c)) {
            System.out.println("a is largest number.");
        } else if ((b > a) && (b > c)) {
            System.out.println("b is largest.");
        } else {
            System.out.println("c is largest number.");
        }
    }

    int isGreater(int a, int b, int c) {
        if ((a > b) && (a > c)) {
            return a;
        } else if ((b > a) && (b > c)) {
            return b;
        } else {
            return c;
        }
    }

    public static void main(String[] args) {
        methods8 m = new methods8();
        m.maxofThree(100, 30, 55);
        int s = m.isGreater(25, 70, 15);
        System.out.println(s);
    }
}
