public class precedence {
    public static void main(String[] args) {
        int num1 = 20;
        int num2 = 5;
        int num3 = 45;
        System.out.println("==The values are===");
        System.out.println("num1 = " + num1);
        System.out.println("num2 = " + num2);
        System.out.println("num3 = " + num3);
        System.out.println();

        int result1 = num1 + num2 * num3;
        int result2 = num3 - (num1 / num2);
        int result3 = (num3 - num1) / num2;
        int result4 = num2 - num3 * num1;

        System.out.println("Result 1 = " + result1);
        System.out.println("Result 2 = " + result2);
        System.out.println("Result 3 = " + result3);
        System.out.println("Result 4 = " + result4);
    }
}
