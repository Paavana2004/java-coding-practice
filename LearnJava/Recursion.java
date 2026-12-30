public class Recursion {
    public static void main(String[] args) {
        // fun(3);
        fun3(3);
        print(1);
    }

    public static void fun(int n) {
        if (n > 0) {
            System.out.println(n);
            fun(n - 1);
        }
    }

    public static void fun2(int n) {
        if (n > 0) {
            fun2(n - 1);
            System.out.println(n);
        }
    }

    public static void fun3(int n) {
        if (n > 0) {
            System.out.println(n);
            fun3(n - 1);
            System.out.println(n);
        }
    }

    public static void print(int i) {
        if (i > 5) {
            return;
        }
        System.out.println(i);
        print(i + 1);
    }
}
