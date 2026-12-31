public class InsertingDemo {
    int[] array;
    int length;
    int rightIndex;

    InsertingDemo() {
        length = 5;
        array = new int[length];
        rightIndex = 0;
    }

    public void insertAtEnd(int value) {
        if (rightIndex == length) {
            System.out.println("Array is Full.");
            return;
        } else {
            array[rightIndex] = value;
            rightIndex++;
        }

    }

    public void insertAtStart(int value) {
        if (rightIndex == length) {
            System.out.println("Array is Full.");
            return;
        }
        for (int index = rightIndex - 1; index >= 0; index--) {
            array[index + 1] = array[index]; // Logic
        }
        array[0] = value;
        rightIndex++;
    }

    public void insertAtPosition(int position, int value) {
        if (rightIndex == length) {
            System.out.println("Array is Full.");
            return;
        }
        if (position < 0 || position >= length) {
            System.out.println("Array is invalid.");
            return;
        }
        for (int index = rightIndex - 1; index >= position; index--) {
            array[index + 1] = array[index];
        }
        array[position] = value;
        rightIndex++;
    }

    public void printElements() {
        for (int i = 0; i < length; i++) {
            System.out.println(i + " -> " + array[i]);
        }
    }
}
