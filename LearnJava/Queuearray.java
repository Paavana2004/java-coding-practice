public class Queuearray {
    int size;
    int front;
    int rear;
    int[] queue;

    Queuearray(int size) {
        this.size = size;
        front = -1;
        rear = -1;
        queue = new int[size];
    }

    // enqueue()
    public void enqueue(int value) {
        if (isFull()) {
            System.out.println("Queue is Full.");
            return;
        }
        rear++;
        queue[rear] = value;
        System.out.println(value + " --> Inserted");
    }

    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is Empty.");
            return -1;
        }
        front++;
        int value = queue[front];
        return value;
    }

    public boolean isEmpty() {
        return front == rear;
    }

    public boolean isFull() {
        return rear == size - 1;
    }

    public int first() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return -1;
        }
        return queue[front + 1];
    }

    public int last() {
        if (isEmpty()) {
            System.out.println("Queue is Empty.");
            return -1;
        }
        return queue[rear];
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }
        for (int i = front + 1; i <= rear; i++) {
            System.out.println(queue[i]);
        }
    }
}