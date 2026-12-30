public class bitwise {
    public static void main(String[] args) {
        int x = 10;
        int y = 6;
        int z = x & y;
        int w = x | y;
        int v = x ^ y;
        int u = ~y;// unary operator
        System.out.println(z);
        System.out.println(w);
        System.out.println(v);
        System.out.println(u);

        System.out.println("Left Shift");
        int a = 10;
        System.out.println("Left Shift by 2: " + (a << 2));
        int b = -10;
        System.out.println("Right shift by 1: " + (b >> 1));
        System.out.println("Right shift by 2: " + (b >> 2));
        System.out.println("Right shift by 3: " + (b >> 3));

        int c = -10;
        System.out.println(c >>> 3);
    }
}
