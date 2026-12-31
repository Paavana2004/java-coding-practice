public class methods1 {

    static int max(int x, int y) {// --recieving data-- formal parametrs
        if (x > y)
            return x;
        else
            return y;
        // System.out.println(a); because a is not there in this method
    }

    public static void main(String[] args) {
        int a = 10, b = 15; // parameter passing -- sending data-- actual parameters
        int c = max(a, b);
        System.out.println(c);
        // System.out.println(x); because x is not present in this method this is an
        // example of scope
    }
}
