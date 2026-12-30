import java.util.Scanner;

public class countofrepeat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the key : ");
        int key = sc.nextInt();

        int result = countOfRepeatedNumber(0, 10, 20, 20, 30, 20, 40, 20);
        System.out.println("The repeated numbers are :" + result);
    }

    static int countOfRepeatedNumber(int key, int... numbers) {

        int count = 0;
        for (int x : numbers) {
            if (x == key) {
                count++;
            }
        }
        return count;
    }
}
