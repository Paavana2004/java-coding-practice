public class methods5 {
    // static void addTwoNumbers(int a, int b) {
    // System.out.println(a + b);
    // }

    public static void main(String[] args) {
        // addTwoNumbers(20, 30);
        methods5 m = new methods5();
        m.addTwoNumbers(20, 30);
        int c = m.addingNumbers(59, 61);
        System.out.println(c);
    }

    void addTwoNumbers(int a, int b) {
        System.out.println(a + b);

    }

    int addingNumbers(int x, int y) {
        return x + y;
    }
}
