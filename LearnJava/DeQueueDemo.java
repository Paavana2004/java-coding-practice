import java.util.ArrayDeque;
import java.util.Deque;

public class DeQueueDemo {
    void main() {
        DemoDeque();
    }

    public static void DemoDeque() {
        ArrayDeque<Integer> myQueue = new ArrayDeque<Integer>();

        // Insertion

        // Queue methods returns boolean

        myQueue.push(1);
        System.out.println(myQueue);

        myQueue.offer(2);
        System.out.println(myQueue);

        myQueue.offerFirst(3);
        System.out.println(myQueue);

        myQueue.offerLast(4);
        System.out.println(myQueue);

        System.out.println(myQueue.poll());
        System.out.println(myQueue.pollFirst());
        System.out.println(myQueue.pollLast());

        myQueue.add(5);
        System.out.println(myQueue);

        myQueue.addFirst(6);
        System.out.println(myQueue);

        myQueue.addLast(7);
        System.out.println(myQueue);

        System.out.println(myQueue.remove());
        System.out.println(myQueue.removeFirst());
        System.out.println(myQueue.removeLast());

        // Stack methods
        myQueue.push(1);
        System.out.println(myQueue);

        System.out.println(myQueue.pop());
        System.out.println(myQueue.peek());

    }
}
