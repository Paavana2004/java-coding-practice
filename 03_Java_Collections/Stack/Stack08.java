public class Stack08 {
    int size;
    int top;
    int array[];
    char[] array1;

    Stack08(int size) {
        this.size = size;
        top = -1;
        array = new int[size];
        array1 = new char[size];
    }

    boolean isEmpty() {
        return top == -1;
    }

    boolean isFull() {
        return top == size - 1;
    }

    void push(int value) {
        if (isFull()) {
            System.out.println("Stack overflow");
            return;
        } else {
            top++;
            array[top] = value;
        }
    }

    int peek(int position) {
        int index = top - position + 1;
        if (index < 0 || index > top) {
            System.out.println("Invalid position.");
            return -1;
        }
        return array[index];
    }

    int pop() {
        if (isEmpty()) {
            System.out.println("Stack is Empty.");
            return -1;
        }
        int value = array[top];
        top--;
        return value;
    }

    int stackTop() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return -1;
        }
        return array[top];
    }

    void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return;
        }
        System.out.println("Stack Elements : ");
        for (int i = top; i >= 0; i--) {
            System.out.println(array[i]);
        }
    }

    void insertAtBottom(int value) {
        for (int i = top; i >= 0; i--) {
            array[i + 1] = array[i];
        }
        array[0] = value;
        top = top + 1;
    }

}
