public class MyArray {
    int array[]; // place to store elements
    int length; // total size of the array
    int rightIndex; // pointing at empty box

    public MyArray() {
        length = 5;
        array = new int[length]; // [0][0][0][0][0]
        rightIndex = 0;
    }
    // insert At end

    public void insertAtEnd(int value) {
        if (rightIndex == length) {
            System.out.println("Array is Full.");
            return;
        }
        array[rightIndex] = value;
        rightIndex++;
        // System.out.println(value);
        // System.out.println(array[rightIndex]); // [50][0][0][0][0] illi second index
        // alli value na print maduthe
        // System.out.println(array[0]);
    }

    public void insertAtStart(int value) {
        if (rightIndex == length) {
            System.out.println("Array is Full.");
            return;
        }
        // Shift Elements
        // Shift element from one position to right
        for (int i = rightIndex; i >= 0; i--) {
            array[i + 1] = array[i];

        }
        array[0] = value;
        rightIndex++;
        // System.out.print(Arrays.toString(array));
    }

    public void insertAtPosition(int position, int value) {
        if (rightIndex == length) {
            System.out.println("Array is Full.");
            return;
        }
        if (position < 0 || position >= length) {
            System.out.println("Invalid position.");
            return;
        }
        for (int i = rightIndex - 1; i >= position; i--) {
            array[i + 1] = array[i];
        }
        array[position] = value;
        rightIndex++;
    }

    public void deleteFromEnd() {
        if (rightIndex == 0) {
            System.out.println("Array is empty. ");
            return;
        }
        array[rightIndex - 1] = 0;
        rightIndex--;
    }

    public void deleteFromStart() {
        if (rightIndex == 0) {
            System.out.println("Array is Empty.");
        }
        for (int i = 0; i < rightIndex - 1; i++) {
            array[i] = array[i + 1];
        }
        rightIndex--;
        array[rightIndex] = 0;
    }

    public void deleteFromAnyPosition(int position) {
        if (rightIndex == 0) {
            System.out.println("Array is Empty.");
            return;
        }
        if (position < 0 || position >= length) {
            System.out.println("Invalid Position.");
            return;
        }

        for (int i = position; i < rightIndex - 1; i++) {
            array[i] = array[i + 1];
        }
        rightIndex--;
        array[rightIndex] = 0;
    }

    public void printElements() {
        System.out.println("index\tvalue");
        for (int i = 0; i < length; i++) {
            System.out.println(i + "\t" + array[i]);
            System.out.println();
        }
    }
}