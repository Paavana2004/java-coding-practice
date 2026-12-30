public class masking {
    public static void main(String[] args) {
        int num1 = 13;
        int mask = 8;
        int value = (num1 & mask);
        if (value != 0) {
            System.out.println("Bit is ON :" + Integer.toBinaryString(value));
        } else {
            System.out.println("Bit is OFF");
        }
    }
}
