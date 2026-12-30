public class StackPractice {
    public static void main(String[] args) {
        int array[] = { 10, 20, 50, 30, 5 };
        int top = -1;
        int stack[] = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            top++;
            stack[top] = array[i];
        }

        for (int i = top; i >= 0; i--) {
            System.out.println(stack[i]);
        }
        System.out.println();

        /*
         * for (int i = 0; i < stack.length; i++) {
         * System.out.println(stack[i]);
         * }
         */

        /*
         * int max = stack[top];
         * for (int i = top; i >= 0; i--) {
         * if (stack[i] > max) {
         * max = stack[i];
         * }
         * }
         * System.out.println(max);
         */
    }
}
