public class precision {
    public static void main(String[] args) {

        double x = 8.1;

        long bits = Double.doubleToRawLongBits(x);

        long sign = (bits >>> 63) & 1;
        long exponent = (bits >>> 52) & 0x7FF;
        long fraction = bits & 0xFFFFFFFFFFFFFL;

        System.out.println("Value     : " + x);
        System.out.println("Sign      : " + sign);
        System.out.println("Exponent  : " + Long.toBinaryString(exponent));
        System.out.println("Fraction  : " +
                String.format("%52s", Long.toBinaryString(fraction))
                        .replace(' ', '0'));
    }
}
