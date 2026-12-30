//Circular queue using array
//Approach:
// 1. One array location is always left empty -- sacrifice
// Because --> To avoid ambiguity of empty or full
// 2. front points to the empty location before the first element(front = 0)
// 3. rear points to the last inserted element 
//Empty condition : front == rear
//Full condition : (rear + 1) % size == front 
//Because one location is always empty ,an array of size N can store only N - 1 elements
// Time complexity: Enqueue -- O(1) , Dequeue -- O(1) 
// Space complexity: O(n)
public class CircularQueue {
    int size;
    int front;
    int rear;
    int[] queue;

    // Constructor - creates a circular queue
    // Initially : front = 0, rear = 0
    // queue is empty because front == rear

    public CircularQueue(int size) {
        this.size = size;
        queue = new int[size];
        front = 0;
        rear = 0;
    }

    // Check if the queue is full
    // Queue becomes full when next position of rear becomes front

    public boolean isFull() {
        return (rear + 1) % size == front;
    }

    // check if queue is empty
    // Queue is empty when front == rear
    public boolean isEmpty() {
        return front == rear;
    }

    // Insert element -- enqueue
    // Steps:
    // 1. Check if queue is full
    // 2. Move rear one step
    // 3.Insert element

    public void enqueue(int value) {
        if (isFull()) {
            System.out.println("Queue is Full.");
            return;
        }
        rear = (rear + 1) % size;
        queue[rear] = value;
    }

    // Remove Element - dequeue
    // Steps :
    // 1. Check is empty
    // 2. move front one step
    // 3. retrun removed element

    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue empty.");
            return -1;
        }
        front = (front + 1) % size;
        return queue[front];
    }

    // return front element
    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return -1;
        }
        return queue[(front + 1) % size];
    }

    // Display
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is Empty.");
            return;
        }

        int i = (front + 1) % size;

        do {

            System.out.print(queue[i] + " ");
            i = (i + 1) % size;

        } while (i != (rear + 1) % size);
    }

    public static void main(String[] args) {
        CircularQueue object = new CircularQueue(7);

        object.enqueue(10);
        object.enqueue(20);
        object.enqueue(30);
        object.enqueue(40);
        object.enqueue(50);
        object.enqueue(60);

        System.out.println();

        object.display();

        System.out.println();

        System.out.println("Deleted :" + object.dequeue());
        System.out.println("Deleted :" + object.dequeue());

        System.out.println();

        object.display();

        System.out.println();

        object.enqueue(70);
        object.enqueue(80);

        object.display();
    }
}
