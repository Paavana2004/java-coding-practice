public class day8 {
    public static void main(String[] args) {
        // BYTE + FLOAT = FLOAT
        // byte a = 10;
        // float b = 20.1f;
        // System.out.println(a + b);

        // LOSSY CONVERSION
        /*
         * byte a = 10;
         * byte b = 20;
         * int c = a + b;//Type conversion
         * System.out.println(c);
         */

        // BYTE AND SHORT = SHORT
        /*
         * byte a = 10;
         * short b = 50;
         * System.out.println(a + b);
         */

        // BYTE + FLOAT = FLOAT
        /*
         * byte a = 10;
         * float b = 30.8f;
         * System.out.println(a + b);
         */

        // float + double = double
        /*
         * float a = 10.5f;
         * double b = 3.1456789;
         * System.out.println(a + b);
         */

        // integer and double = double
        /*
         * int a = 10;
         * double b = 3.145678895;
         * System.out.println(a + b);
         */

        // short and short
        short a = 10;
        short b = 20;
        int c = a + b;
        System.out.println(c);

        // int and int
        int i = 10;
        int j = 20;
        int k = i + j;
        System.out.println(k);

        // char and char
        char p = 'a';
        char q = 'A';
        int r = p + q;
        System.out.println(r);

        // int and char
        char h = 'p';
        int l = 20;
        int m = h + l;
        System.out.println(m);

        // int and short
        int n = 20;
        short s = 30;
        int o = n + s;
        System.out.println(o);

        // short and char
        char c1 = 'a';
        short s1 = 12;
        int s2 = c1 + s1;
        System.out.println(s2);

        // int and long
        int a1 = 10;
        long b1 = 20000000l;
        long c2 = a1 + b1;
        System.out.println(c2);

        // long and float
        long p1 = 8888888l;
        float q1 = 12.4f;
        float r1 = p1 + q1;// doubt
        System.out.println(r1);

        // float and double
        float e = 28.56f;
        double f = 222.456778;
        double g = e + f;
        System.out.println(g);
    }
}
