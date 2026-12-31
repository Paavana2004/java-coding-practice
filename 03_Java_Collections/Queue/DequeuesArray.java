public class DequeuesArray {
    // Step 1: Declare Variables -- blueprint
    int front;
    int rear;
    int size;
    int[] deque; // many things // Collection of elements

    // Step 2: Constructor
    public DequeuesArray(int size) {
        this.size = size;
        deque = new int[size];

        // Initially queue is empty
        front = -1;
        rear = -1;

    }

    // Insert from front
    public void insertFront(int value) {
        // Step 1: Check Overflow
        if ((front == 0 && rear == size - 1) || (front == rear + 1)) {
            System.out.println("DEqueue OverFlow");
            return;
        }

        // Step 2: Empty DeQueue
        if (front == -1) {
            front = rear = 0;
        }

        // step 3: circular movement
        else if (front == 0) {
            front = size - 1;
        }

        // Step 4 : Move front backward
        else {
            front--;
        }

        // step 5: insert element
        deque[front] = value;
    }

    // insert from rear
    public void insertRear(int value) {
        // Step 1 : overflow check
        if ((front == 0 && rear == size - 1) || (front == rear + 1)) {
            System.out.println("Deque Overflow");
            return;
        }
        // Step 2: Empty DeQueue
        if (front == -1) {
            front = rear = 0;
        }

        // step 3 : Circular movement
        else if (rear == size - 1) {
            rear = 0;
        }

        // Step 4: Move rear forward
        else {
            rear++;
        }

        // Step 5: Insert element
        deque[rear] = value;
    }

    // Delete from front
    public int deleteFront() {
        // step 1: check underflow
        if (front == -1) {
            System.out.println("DEque Underflow.");
            return -1;
        }
        int value = deque[front];

        // step 2 : single element
        if (front == rear) {
            front = rear - 1;
        }

        // step 3: circular movement
        else if (front == size - 1) {
            front = 0;
        }

        // step 4 : move front
        else {
            front++;
        }
        return value;
    }

    // delete from rear
    public int deleteRear() {
        // step 1: underflow
        if (rear == -1) {
            System.out.println("Underflow");
            return -1;
        }
        int value = deque[rear];
        // step 2 : single element
        if (front == rear) {
            front = rear = -1;
        }

        // step 3: cirular movement
        else if (rear == 0) {
            rear = size - 1;
        }

        // step 4:
        else {
            rear--;
        }
        return value;
    }

    public void display() {
        if (front == -1) {
            System.out.println("DEque empty.");
            return;
        }
        int i = front;
        while (true) {
            System.out.println(deque[i]);
            if (i == rear) {
                break;
            }
            i = (i + 1) % size;
        }
    }

    public static void main(String[] args) {
        DequeuesArray dq = new DequeuesArray(5);

        dq.insertFront(10);
        dq.insertFront(20);
        dq.insertFront(30);

        System.out.println();

    }
}
