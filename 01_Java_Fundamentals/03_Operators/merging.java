public class merging {
    public static void main(String[] args) {
        int num1 = 5;
        int value1 = (num1 | 0);

        int num2 = 10;
        int value2 = (num2 << 4);
        int result = value1 | value2;
        System.out.println(Integer.toBinaryString(result));
    }
}
