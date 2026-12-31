import java.util.ArrayList;

public class StackUsingArrayList {
    private int size = 0;

    StackUsingArrayList(int size) {
        this.size = size;
    }

    ArrayList<Integer> myStack = new ArrayList<>();

    void push(int value) {
        if (myStack.size() == this.size) {
            System.out.println("Stack is full.");
            return;
        }
        myStack.addLast(value);
    }

    int peek() {
        if (myStack.size() == 0) {
            System.out.println("Stack is Empty.");
            return -1;
        }
        return myStack.get(myStack.size() - 1);
    }

    int pop() {
        if (myStack.size() == 0) {
            System.out.println("Stack is Empty.");
            return -1;
        }
        int value = myStack.getLast();
        myStack.removeLast();
        return value;
    }

    void isEmpty() {
        if (myStack.size() == 0) {
            System.out.println("Stack is Empty.");
            return;
        }
    }

    void isFull() {
        if (myStack.size() == this.size) {
            System.out.println("Stack is full.");
            return;
        }
    }

    void display() {
        for (int value : myStack) {
            System.out.println(value);
        }
    }

    public static void main(String[] args) {
        StackUsingArrayList mystack = new StackUsingArrayList(5);

        System.out.println("Pushing the elements : ");
        mystack.push(10);
        mystack.push(20);
        mystack.push(30);

        mystack.display();
        System.out.println();

        System.out.println("Peek value :");
        int value = mystack.peek();
        System.out.println(value);

        System.out.println();

        System.out.println("Popped Element :");
        int poppedelement = mystack.pop();
        System.out.println(poppedelement);

        System.out.println();

        System.out.println("After popping :");
        mystack.display();
    }
}