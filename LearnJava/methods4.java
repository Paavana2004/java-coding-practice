
public class methods4 {

    // FOUR WAYS OF WRITING METHODS

    // no arguements , no return
    void greet() {
        System.out.println("Hii, Good Morning");
    }

    // 2 arguements but no return
    void printSum(int a, int b) {
        int sum = a + b;
        System.out.println(sum);
    }

    // no arguements but return
    int getNumber() {
        return 100;
    }

    // args and return
    int max(int x, int y) {
        if (x > y)
            return x;
        else
            return y;
    }

    public static void main(String[] args) {
        // different objects different methods
        // methods4 a = new methods4();
        // a.greet();

        // methods4 b = new methods4();
        // b.printSum(10, 15);

        // methods4 c = new methods4();
        // int d = c.getNumber();
        // System.out.println(d);

        // methods4 e = new methods4();
        // int f = e.max(25, 20);
        //
        System.out.println(f);

        methods4 m = new methods4();
        // 01
        m.greet();

        // 02
        m.printSum(10, 15);

        // 03
        int c = m.getNumber();
        System.out.println(c);

        // 04
        int d = m.max(25, 20);
        System.out.println(d);
    }
}
