import java.util.Stack;

public class MinimumElement {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        stack.push(20);
        stack.push(40);
        stack.push(50);
        stack.push(10);
        stack.push(30);

        int min = findMinimumElement(stack);
        System.out.println(min);
    }

    static int findMinimumElement(Stack<Integer> stack) {
        int min = Integer.MAX_VALUE;
        int index = stack.size() - 1;
        while (index >= 0) {
            if (min > stack.get(index)) {
                min = stack.get(index);
            }
            index--;
        }
        return min;
    }
}
