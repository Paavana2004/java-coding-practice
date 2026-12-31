import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class StackGenerics<T> {

    int size;
    Object[] stackarray;
    int top;

    public StackGenerics(int size) {
        this.size = size;
        this.top = -1;
        stackarray = new Object[size];
    }

    // isEmpty
    boolean isEmpty() {
        return top == -1;
    }

    // ifFUll
    boolean isFull() {
        return top == size - 1;
    }

    // push()
    void push(T value) {
        if (isFull()) {
            System.out.println("it is full");
            return;
        }
        top++;
        stackarray[top] = value;

        // System.out.println(value + " added to stack");
    }

    // pop()
    T pop() {
        if (isEmpty()) {
            System.out.println("stack empty");
            return null;
        }
        T index = (T) stackarray[top];
        top--;

        return index;
    }

    // stacktop()
    T stacktop() {
        if (isEmpty()) {
            System.out.println("stack is empty");
            return null;
        }
        return (T) stackarray[top];
    }

    // peek()
    T peek(int position) {
        int index = top - position + 1;

        if (index < 0 || index > top) {
            System.out.println("invalid position");
            return null;
        }
        return (T) stackarray[index];
    }

    // display()
    void display() {
        if (isEmpty()) {
            System.out.println("stack is empty");
            return;
        }
        System.out.println("stack elements");
        for (int i = top; i >= 0; i--) {
            System.out.println(stackarray[i]);
        }
    }

    // reverse display
    void revDisplay() {
        if (isEmpty()) {
            System.out.println("stack is empty");
            return;
        }
        System.out.println("stack elements");
        for (int i = 0; i <= top; i++) {
            System.out.println(stackarray[i]);
        }
    }

    void insertAtBottom(T value) {
        if (top == size - 1) {
            System.out.println("Stack Overflow");
            return;
        }
        for (int i = top; i >= 0; i--) {
            stackarray[i + 1] = stackarray[i];
        }
        stackarray[0] = value;
        top++;

    }

    public static void main(String[] args) {
        StackGenerics<Integer> mystack = new StackGenerics<>(5);

        mystack.push(5);
        mystack.push(6);

        StackGenerics<String> myStackStr = new StackGenerics<>(5);
        myStackStr.push("paavana");
        myStackStr.push("vindhyamd");

        Box<Integer> myBox = new Box<>(5);
        myBox.set(5);
        System.out.println(myBox.toString());
        System.out.println(myBox.get());

        Pair<String, Integer> pairs = new Pair<String, Integer>("Paavana", 25);
        System.out.println(pairs.getKey());
        System.out.println(pairs.getValue());

        ArrayList<Integer> myList = new ArrayList<>();
        myList.add(10);
        myList.add(20);
        myList.add(30);
        myList.add(40);
        myList.add(50);
        myList.remove(2);

        for (int i = 0; i < myList.size(); i++) {
            System.out.println(myList.get(i));
        }

        /*
         * ArrayList<String> myListNames = new ArrayList<>();
         * myListNames.add("Paavana");
         * myListNames.add("Vindhya");
         * myListNames.add("Mansa");
         * myListNames.add("Pradhnya");
         * myListNames.remove("Paavana");
         * 
         * for (int i = 0; i < myListNames.size(); i++) {
         * System.out.println(myList.get(i));
         * }
         */

        /*
         * HashMap<String, Integer> myMap = new HashMap<>();
         * myMap.put("paavana", 12);
         * 
         * HashSet<String> mySet = new HashSet<>();
         * mySet.add("paavana");
         */
    }
}
