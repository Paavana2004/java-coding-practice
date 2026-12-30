public class precise {
    public static void main(String[] args) {

        double x = 8.1;

        System.out.println("Value: " + x);
        System.out.println("Binary bits: " +
                Long.toBinaryString(Double.doubleToRawLongBits(x)));
    }
}
