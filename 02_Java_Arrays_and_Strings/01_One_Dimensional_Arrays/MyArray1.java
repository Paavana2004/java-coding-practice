public class MyArray1 {
    int length;
    int array[];
    int rightIndex;

    MyArray1() {
        length = 5;
        array = new int[length];
        rightIndex = 0;
    }

    public void insertAtEnd(int value) {
        if (rightIndex == array.length) {
            System.out.println("Array is Full.");
            return;
        }
        array[rightIndex] = value;
        rightIndex++;
    }

    public void insertAtStart(int value) {
        if (rightIndex == array.length) {
            System.out.println("Array is Full.");
            return;
        }
        for (int i = rightIndex - 1; i >= 0; i--) {
            array[i + 1] = array[i];
        }
        array[0] = value;
        rightIndex++;

    }

    public void insertAtPosition(int value, int position) {
        if (position < 0 || position > rightIndex) {
            System.out.println("Invalid Position");
            return;
        }
        if (rightIndex == array.length) {
            System.out.println("Array is full.");
            return;
        }
        for (int i = rightIndex - 1; i >= position; i--) {
            array[i + 1] = array[i];
        }
        array[position] = value;
        rightIndex++;
    }

    public void deletAtEnd() {
        if (rightIndex == 0) {
            System.out.println("No elments can be deleted.");
            return;
        }
        array[rightIndex - 1] = 0;
        rightIndex--;
    }

    public void deletAtStart() {
        if (rightIndex == 0) {
            System.out.println("No elements.");
            return;
        }
        for (int i = 0; i < rightIndex - 1; i++) {
            array[i] = array[i + 1];
        }
        array[rightIndex - 1] = 0;
        rightIndex--;
    }

    public void deletePosition(int position) {
        if (rightIndex == 0) {
            System.out.println("No elements.");
            return;
        }
        if (position < 0 || position > rightIndex - 1) {
            System.out.println("Invalid Position");
            return;
        }
        for (int i = position; i < rightIndex - 1; i++) {
            array[i] = array[i + 1];
        }
        array[rightIndex - 1] = 0;
        rightIndex--;
    }

    public void printElements() {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
    }
}
