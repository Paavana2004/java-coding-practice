public class Stack15 {
    Node26 top;

    Stack15() {
        this.top = null;
    }

    public void push(int data) {
        Node26 newNode = new Node26(data);
        if (this.top == null) {
            this.top = newNode;
            return;
        }
        newNode.next = this.top;
        this.top = newNode;
    }

    public int peek() {
        if (this.top == null) {
            System.out.println("Stack is empty.");
            return -1;
        }
        int value = this.top.data;
        return value;
    }

    public int pop() {
        if (this.top == null) {
            System.out.println("stack is empty.");
            return -1;
        }
        int value = this.top.data;
        this.top = this.top.next;
        return value;
    }

    public void display() {
        if (this.top == null) {
            System.out.println("Stack is Empty.");
            return;
        }
        Node26 currentHead = this.top;
        System.out.print("top --> ");
        while (currentHead != null) {
            System.out.print(currentHead.data + " --> ");
            currentHead = currentHead.next;
        }
        System.out.print(" null");
    }

    public static void main(String[] args) {
        Stack15 stack = new Stack15();

        stack.pop();
        stack.peek();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        stack.display();

        System.out.println();

        System.out.println(stack.pop());

        System.out.parrarintln(stack.peek());
    }
}
