import java.util.Stack;

public class MaximumElement {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        stack.push(20);
        stack.push(40);
        stack.push(50);
        stack.push(10);
        stack.push(30);

        int max = findMaximumElement(stack);
        System.out.println(max);
    }

    static int findMaximumElement(Stack<Integer> stack) {
        int max = Integer.MIN_VALUE;
        int index = stack.size() - 1;
        while (index >= 0) {
            if (max < stack.get(index)) {
                max = stack.get(index);
            }
            index--;
        }
        return max;
    }
}
