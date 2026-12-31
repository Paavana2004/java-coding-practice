public class program15 {
    public static void main(String[] args) {
        int temp;
        int num1 = 10;
        int num2 = 20;
        System.out.println("Before Swapping");
        System.out.println("value1 = " + num1);
        System.out.println("value2 = " + num2);
        temp = num1;
        num1 = num2;
        num2 = temp;
        System.out.println();
        System.out.println("After swapping");
        System.out.println("value1 = " + num1);
        System.out.println("value2 = " + num2);
    }
}
