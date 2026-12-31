import java.util.Stack;

class Array1 {
    public static void main(String[] args) {
        int array[] = { 10, 20, 30, 40, 50 };
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < array.length; i++) {
            stack.push(array[i]);
        }
        System.out.println(stack);
    }

}