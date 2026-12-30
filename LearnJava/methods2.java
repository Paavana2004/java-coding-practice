public class methods2 {

    // FOUR WAYS OF WRITING METHODS

    // no arguements , no return
    static void greet() {
        System.out.println("Hii, Good Morning");
    }

    // 2 arguements but no return
    static void printSum(int a, int b) {
        int sum = a + b;
        System.out.println(sum);
    }

    // no arguements but return
    static int getNumber() {
        return 100;
    }

    // args and return
    static int max(int x, int y) {
        if (x > y)
            return x;
        else
            return y;
    }

    public static void main(String[] args) {

        // 01
        greet();

        // 02
        printSum(10, 15);

        // 03
        int c = getNumber();
        System.out.println(c);

        // 04
        int d = max(25, 20);
        System.out.println(d);
    }
}
