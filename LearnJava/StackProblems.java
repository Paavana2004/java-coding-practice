public class StackProblems {
    public static void main(String[] args) {
        String expression = "((a + b)";
        boolean result = isexpressionBalanced(expression);
        System.out.println(result);
    }

    static boolean isexpressionBalanced(String exp) {
        if (exp == null) {
            return false;
        }
        Stack2 myStack = new Stack2(exp.length());
        boolean found = true;
        for (int i = 0; i < exp.length(); i++) {
            char ch = exp.charAt(i);
            if (ch == '(') {
                myStack.push(ch);
                continue;
            } else if (ch == ')') {
                if (myStack.peek() == -1) {
                    found = false;
                    break;
                }
                myStack.pop();
            }
        }
        if (myStack.peek() != -1) {
            found = false;
        }
        return found;
    }
}
