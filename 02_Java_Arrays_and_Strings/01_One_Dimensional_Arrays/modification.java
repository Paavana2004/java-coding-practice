import java.util.Arrays;
import java.util.Scanner;

public class modification {
    public static void main(String...args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of Array :");
        int n = sc.nextInt();

        int a[] = new int[5];// 5 yake pass madbeku ?? because astu indxes create aagbekalla
        System.out.println("Enter " + n + " elements :");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt(); // ondh ondhe element bandhu kuthkoluthe
        }
        modification obj = new modification();
        obj.display(a);

        obj.modifyUsingFor(a);

        obj.modifyUsingForEach(a);

    }

    void display(int a[]) {
        System.out.println(Arrays.toString(a));
    }

    void modifyUsingForEach(int a[]) {
        for (int x : a) {
            x = x * 10;
            System.out.println(x);
        }
    }

    void modifyUsingFor(int a[]) {
        for (int i = 0; i < a.length; i++) {
            a[i] = a[i] * 10;
            System.out.println(a[i]);
        }
    }
}
