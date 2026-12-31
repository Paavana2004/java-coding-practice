public class Stack {

    int stack[] = new int[5];
    int top = -1; // which tells currently stack is empty

    void pushanElement(int value) {
        if (top == stack.length - 1) {
            System.out.println("Stack Overflow.");
        } else {
            top++;
            stack[top] = value;
        }
    }

    void popanElement() {
        int poppedElement = stack[top];
        if (top == -1) {
            System.out.println("Stack is Empty.");
        } else {
            top--;
        }
        System.out.println("Popped an element :" + poppedElement);
    }

    void peek() {
        if (top == -1) {
            System.out.println("Stack is empty.");
        } else {
            System.out.println("Top element :" + stack[top]);
        }
    }

    void printElements() {
        for (int i = top; i >= 0; i--) {
            System.out.println(stack[i]);
        }
    }
}
