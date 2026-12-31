public class Bubblesort {
    public static void main(String[] args) {
        int array[] = { 10, 30, 50, 20, 1 };
        System.out.println("Before Sorting :");
        printElements(array);

        System.out.println();

        System.out.println("After Sorting :");
        BubbleSort(array);
        printElements(array);

        System.out.println();
        greaterandlesser(array);
    }

    static void BubbleSort(int[] array) {
        if (array == null || array.length == 0) {
            return;
        }
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length - 1; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }

    static void greaterandlesser(int array[]) {
        for (int i = 0; i < array.length; i++) {
            System.out.println();
            for (int j = 0; j < array.length; j++) {
                if (array[i] > array[j]) {
                    System.out.print(i + " -> ");
                    System.out.println(array[i] + ">" + array[j]);
                } else if (array[i] < array[j]) {
                    System.out.print(i + " -> ");
                    System.out.println(array[i] + "<" + array[j]);
                } else if (array[i] == array[j]) {
                    System.out.print(i + " -> ");
                    System.out.println(array[i] + "==" + array[j]);
                }
            }
        }
    }

    static void printElements(int array[]) {
        for (int value : array) {
            System.out.print(value);
            if (value < array.length) {
                System.out.print(" , ");
            }
        }
        System.out.println();
    }
}