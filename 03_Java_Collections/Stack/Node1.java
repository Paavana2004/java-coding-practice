class Node1 {
    int data;
    Node1 next;

    Node1(int data) {
        this.data = data;
        next = null;
    }
}

class stackLL {
    Node1 top;

    stackLL() {
        top = null;// no node is created
    }

    // push()
    public void push(int value) {
        Node1 newNode = new Node1(value);// created a node that should be inserted

        newNode.next = top;// its holding heads address

        top = newNode;// head is now pointing to new node head - 40 - 30 - 20 -10

        System.out.println(value + "pushed");
    }

    // pop()
    public int pop() {
        if (isEmpty()) {
            System.out.println("stack is Empty");
            return -1;
        }
        int value = top.data;// store value before deletig so that we dont lose it

        top = top.next;// this deletes first value

        return value;// temporarily we had stored value in value variable which was
    }

    // peek()
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        return top.data;// 30 is here because 40 was deleted
    }

    // peek at position
    // posn starts from 1 (top == position 1)
    public int peek(int position) {
        if (position <= 0) {
            System.out.println("Invalid Position.");
            return -1;
        }

        Node1 temp = top;

        int count = 1;

        while (temp != null && count < position) {
            temp = temp.next;
            count++;
        }
        if (temp == null) {
            System.out.println("Position foes not exist");
            return -1;
        }
        return temp.data;
    }

    // isempty()
    public boolean isEmpty() {
        return top == null;
    }

    // display()
    public void display() {
        if (isEmpty()) {
            System.out.println("stack is empty.");
            return;
        }

        Node1 temp = top;
        while (temp != null) {
            System.out.print(temp.data + " --> ");
            temp = temp.next;
        }
    }
}
