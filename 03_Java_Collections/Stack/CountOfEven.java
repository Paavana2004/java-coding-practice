import java.util.Stack;

public class CountOfEven {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);
        stack.push(8);

        int CountOfEven = getCountOfEven(stack);
        System.out.println(CountOfEven);
    }

    static int getCountOfEven(Stack<Integer> stack) {
        int count = 0;
        int index = stack.size() - 1;
        while (index >= 0) {
            if (stack.get(index) % 2 == 0) {
                count++;
            }
            index--;
        }
        return count;
    }
}
