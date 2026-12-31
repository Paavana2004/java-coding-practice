//Queue using linked list 
//Insertion : Rear
//Deletion : Front 
//FIFO(First In First Out)
// Time Complexity :
//Enqueue :O(1)
//Dequeue : O(1)
//Peek : O(1)
//Display : O(n)
//IsEmpty : O(1)
//Space Complexity : One node uses O(1) space therefore total space used is o(n)

public class QueueOfLinkedList {
    Node12 front;
    Node12 rear;

    QueueOfLinkedList() {
        front = null; // for safety you do this even though java has already set these for null
        rear = null;
    }

    // isEmpty()
    public boolean isEmpty() {
        return front == null;
    }

    // enqueue
    public void enqueue(int value) {

        // Step 1 : create a new node
        Node12 newNode = new Node12(value);

        // Step 2 : Check if the queue is empty
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        }

        // Step 3 : queue already has nodes
        else {
            rear.next = newNode;// connect lastNode to new Node
            rear = newNode; // Move rear
        }
        System.out.println(value + " --> Inserted");
    }

    // Dequeue
    public int dequeue() {

        // Step 1 : check is empty
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return -1;
        }

        // Step 2: store deleted value
        int value = front.data;

        // Step 3 : Move Front
        front = front.next;

        // Step 4 : If queue becomes empty , rear should become null
        if (front == null) {
            rear = null;
        }

        // return deleted
        return value;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return -1;
        }
        return front.data;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return;
        }
        Node12 temp = front;
        System.out.print("front --> ");
        while (temp != null) {
            System.out.print(temp.data);

            if (temp.next != null) {
                System.out.print(" --> ");
            }
            temp = temp.next;
        }
        System.out.print(" --> Rear");
    }

    public static void main(String[] args) {
        QueueOfLinkedList queue = new QueueOfLinkedList();

        System.out.println("-------------------");
        System.out.println("Initially");
        System.out.println("-------------------");

        queue.display();

        System.out.println();

        System.out.println("Is Empty: " + queue.isEmpty());

        System.out.println();

        System.out.println("-------------------");
        System.out.println("Enqueue");
        System.out.println("-------------------");

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);

        System.out.println();

        queue.display();

        System.out.println();

        System.out.println("Front Element :" + queue.peek());

        System.out.println();

        System.out.println("-------------------");
        System.out.println("Dequeue");
        System.out.println("-------------------");

        System.out.println("Remove One Element : " + +queue.dequeue());

        System.out.println();

        queue.display();

        System.out.println();

        System.out.println("-----------------------");

        System.out.println("Dequeue --> " + queue.dequeue());
        System.out.println("Dequeue --> " + queue.dequeue());
        System.out.println("Dequeue --> " + queue.dequeue());
        System.out.println("Dequeue --> " + queue.dequeue());

        System.out.println();

        queue.display();

        System.out.println("Is Empty : " + queue.isEmpty());

        System.out.println();

        System.out.println("Try one more dequeue");

        System.out.println(queue.dequeue());

        System.out.println();

        System.out.println(queue.peek());

        System.out.println();

    }
}
