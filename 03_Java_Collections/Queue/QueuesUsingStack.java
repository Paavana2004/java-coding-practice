import java.util.ArrayDeque;
import java.util.Deque;

public class QueuesUsingStack {
    Deque<Integer> addStack = new ArrayDeque<>();
    Deque<Integer> removeStack = new ArrayDeque<>();

    public void enqueue(int data) {
        addStack.push(data);
    }

    public Integer dequeue() {
        if (addStack.isEmpty() && removeStack.isEmpty()) {
            return -1;
        }
        if (removeStack.isEmpty()) {
            while (!addStack.isEmpty()) {
                int value = addStack.pop();
                removeStack.push(value);
            }
        }
        return removeStack.pop();
    }

    public Integer peek() {
        if (addStack.isEmpty() && removeStack.isEmpty()) {
            return -1;
        }
        if (removeStack.isEmpty()) {
            while (!addStack.isEmpty()) {
                int value = addStack.pop();
                removeStack.push(value);
            }
        }
        return removeStack.peek();
    }

    public void display() {
        System.out.println("Queue elements:");

        for (int value : removeStack) {
            System.out.println(value);
        }

        for (int value : addStack.reversed()) {
            System.out.println(value);
        }
    }
}
