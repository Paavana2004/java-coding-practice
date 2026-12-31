public class StackMain {
    public static void main(String[] args) {
        Stack08 stack = new Stack08(6);

        System.out.println("Is Empty : " + stack.isEmpty());

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        stack.display();

        System.out.println();

        stack.insertAtBottom(5);
        stack.display();

        /*
         * System.out.println("Peek :" + stack.peek(4));
         * System.out.println();
         * System.out.println("Top most Element :" + stack.stackTop());
         * System.out.println();
         * System.out.println("Removing element :" + stack.pop());
         * System.out.println("Removing element :" + stack.pop());
         * System.out.println();
         * System.out.println("After removing: ");
         * stack.display();
         * System.out.println();
         * System.out.println("Is Stack Full ? --> " + stack.isFull());
         * 
         * reverseArray();
         * 
         * System.out.println();
         */
    }

    static void reverseArray() {
        int array[] = { 10, 20, 30, 40, 50 };
        Stack08 stack = new Stack08(array.length);
        for (int i = 0; i < array.length; i++) {
            stack.push(array[i]);
        }
        for (int j = 0; j < array.length; j++) {
            array[j] = stack.pop();
        }
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }
    }
}
