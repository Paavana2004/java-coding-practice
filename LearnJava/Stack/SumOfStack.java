import java.util.Stack;

public class SumOfStack {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        int sum = 0;
        int index = stack.size() - 1;
        while (index >= 0) {
            sum = sum + stack.get(index);
            index--;
        }
        System.out.println(sum);

        int avg = sum / stack.size();
        System.out.println(avg);
    }
}
