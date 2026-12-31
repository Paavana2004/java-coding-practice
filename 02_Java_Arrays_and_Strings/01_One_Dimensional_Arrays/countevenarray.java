import java.util.Scanner;

public class countevenarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array :");
        int n = sc.nextInt();

        int a[] = new int[n];
        System.out.print("Enter the Elements :");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int result = countEven(a);
        System.out.println("The total count of even numbers is :" + result);
    }

    static int countEven(int... a) {
        int count = 0;
        for (int x : a) {
            if (x % 2 == 0) {
                count++;
            }
        }
        return count;
    }
}
