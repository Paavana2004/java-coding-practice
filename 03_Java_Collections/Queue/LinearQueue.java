public class LinearQueue {

    int[] array;
    int front;
    int rear;

    LinearQueue(int size) {

        this.array = new int[size];
        front = -1;
        rear = -1;

    }

    public void enqueue(int data) {
        if (rear == array.length - 1) {
            System.out.println("Queue is Full.");
            return;
        }
        if (front == -1) {
            front = 0;
        }
        rear++;
        array[rear] = data;
    }

    public int dequeue() {
        if (front == -1) {
            System.out.println("Queue is Empty.");
            return -1;
        }
        int value = array[front];
        if (front == rear) {
            front = -1;
            rear = -1;
        } else {
            front++;
        }
        return value;
    }

    public int first() {
        if (front == -1) {
            System.out.println("Queue is empty.");
            return -1;
        }
        return array[front];
    }

    public int last() {
        if (front == -1) {
            System.out.println("Queue is empty.");
            return -1;
        }
        return array[rear];
    }

    public int size() {
        if (front == -1) {
            System.out.println("Queue is empty.");
            return -1;
        }
        return rear - front + 1;
    }

    public void display() {
        if (front == -1) {
            System.out.println("Queue is Empty.");
            return;
        }
        for (int i = front; i <= rear; i++) {
            System.out.print(array[i] + " ");
        }

    }

    public static void main(String[] args) {
        LinearQueue queue = new LinearQueue(5);

        queue.dequeue();

        System.out.println();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);

        queue.display();

        System.out.println();

        queue.enqueue(60);

        System.out.println(queue.first());
        System.out.println(queue.last());

        queue.dequeue();

        System.out.println(queue.first());

        System.out.println(queue.last());

        queue.dequeue();
        queue.dequeue();
        queue.dequeue();
        queue.dequeue();
        queue.dequeue();

    }
}