public class Stack2 {
    private int top = -1;
    private int size = 0;
    private int values[];



    
    public Stack2(int size) {
        this.values = new int[size];
        this.size = size;
    }

    public void push(int value) {
        if (top == size - 1) {
            System.out.println("stack is Full");
            return;
        }
        this.top++;
        this.values[this.top] = value;
    }

    public int peek() {
        if (top == -1) {
            return -1;
        }
        return this.values[this.top];
    }

    public int pop() {
        if (top == -1) {
            return -1;
        }
        int poppingElement = this.top;
        this.top--;
        return this.values[poppingElement];
    }

}
