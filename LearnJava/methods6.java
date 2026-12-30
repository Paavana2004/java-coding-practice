public class methods6 {

    // static int powerofNumbers(int a) {
    // return a * a;
    // }

    public static void main(String[] args) {
        // int b = powerofNumbers(10);
        // System.out.println(b);
        methods6 m = new methods6();
        int c = m.powerofNumbers(10);
        System.out.println(c);
        m.squareofNumbers(20);
    }

    int powerofNumbers(int a) {
        return a * a;
    }

    void squareofNumbers(int b) {
        System.out.println(b * b);
    }
}
