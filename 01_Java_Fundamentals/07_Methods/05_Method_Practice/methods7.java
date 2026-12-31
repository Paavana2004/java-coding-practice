public class methods7 {
    // static
    void evenorOdd(int a) {
        if (a % 2 == 0) {
            System.out.println("This is even number.");
        } else {
            System.out.println("This is odd number.");
        }
    }

    public static void main(String[] args) {
        methods7 m = new methods7();
        m.evenorOdd(6);
    }
}
