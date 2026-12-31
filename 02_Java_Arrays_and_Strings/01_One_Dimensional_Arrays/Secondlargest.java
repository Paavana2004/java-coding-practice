public class Secondlargest {
    public static void main(String[] args) {
        int a[] = { 29, 56, 20, 12, 78, 43 };
        Secondlargest s = new Secondlargest();
        s.findSecondlargest(a);
    }

    // static
    void findSecondlargest(int a[]) {
        int firstLargest = a[0];
        int secondLargest = a[0];
        for (int x : a) {
            if (x > firstLargest) {
                secondLargest = firstLargest;
                firstLargest = x;
            } else if (x > secondLargest) {
                secondLargest = x;
            }
        }
        System.out.println("First Largest number is :" + firstLargest);
        System.out.println("Second Largest number is :" + secondLargest);
    }
}
