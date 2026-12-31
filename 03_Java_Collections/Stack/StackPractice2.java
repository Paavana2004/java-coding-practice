import java.util.Stack;

public class StackPractice2 {
    public static void main(String[] args) {
        reverseArray();

        System.out.println();

        reverseString();

        boolean answer = searchAnElement(5);
        System.out.println(answer);

        copying();

        boolean answer1 = palindrome();
        System.out.println(answer1);

        boolean answer2 = validParenthesis();
        System.out.println(answer2);

        removeAllDuplicates();
    }

    static void reverseArray() {
        int top = -1;

        int array[] = { 1, 2, 3, 4, 5 };

        int stackArray[] = new int[5];

        for (int i = 0; i < array.length; i++) {
            top++;
            stackArray[i] = array[top];
        }
        /*
         * for (int i = top; i >= 0; i--) {
         * System.out.print(stackArray[i] + " ");
         * }
         */
    }

    static void reverseString() {
        String word = "Paavana";
        int top = -1;
        char[] array = new char[word.length()];
        for (int i = 0; i < word.length(); i++) {
            top++;
            array[i] = word.charAt(i);
        }
        for (int i = top; i >= 0; i--) {
            System.out.print(array[i] + " ");
        }
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            count++;
        }
        System.out.println(count);
        System.out.println(top + 1);
    }

    static boolean searchAnElement(int target) {
        int top = -1;

        int array[] = { 1, 2, 3, 4, 5 };

        int stackArray[] = new int[5];

        for (int i = 0; i < array.length; i++) {
            top++;
            stackArray[i] = array[top];
        }

        for (int i = top; i >= 0; i--) {
            if (stackArray[i] == target) {
                return true;
            }
        }
        return false;
    }

    static void copying() {
        int top = -1;

        int array[] = { 1, 2, 3, 4, 5 };

        int stackArray[] = new int[5];

        for (int i = 0; i < array.length; i++) {
            top++;
            stackArray[i] = array[top];
        }
        int[] stackArray1 = new int[stackArray.length];
        int index = 0;
        for (int i = top; i >= 0; i--) {
            stackArray1[index] = stackArray[i];
            index++;
        }
        for (int i = 0; i < stackArray.length; i++) {
            System.out.println(stackArray[i]);
        }

        for (int i = 0; i < stackArray1.length; i++) {
            System.out.println(stackArray1[i]);
        }
    }

    static boolean palindrome() {
        String word = "abca";
        int top = -1;
        char[] array = new char[word.length()];
        for (int i = 0; i < word.length(); i++) {
            top++;
            array[i] = word.charAt(i);
        }
        for (int i = 0; i < top; i++) {
            if (array[i] != array[top--]) {
                return false;
            }
        }
        return true;
    }

    static boolean validParenthesis() {
        String word = "{[()]}";
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.peek();
                if (ch == ')' && top == '(' || ch == '}' && top == '{' || ch == ']' && top == '[') {
                    stack.pop();
                } else {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    static void removeAllDuplicates() {
        String word = "aabbcddc";

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if (!stack.isEmpty() && ch == stack.peek()) {
                stack.pop();
            } else {
                stack.push(ch);
            }
        }
        System.out.println(stack);
    }
}

