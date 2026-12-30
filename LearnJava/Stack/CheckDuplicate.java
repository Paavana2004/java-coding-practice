import java.util.HashMap;
import java.util.Stack;

public class CheckDuplicate {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);
        stack.push(6);

        boolean ans = CheckDuplicate(stack);
        System.out.println(ans);

    }

    static boolean CheckDuplicate(Stack<Integer> stack) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = stack.size() - 1; i >= 0; i--) {
            if (map.containsKey(stack.get(i))) {
                map.put(stack.get(i), map.get(stack.get(i)) + 1);
            } else {
                map.put(stack.get(i), 1);
            }
        }

        // System.out.println(map);
        for (int key : map.keySet()) {
            if (map.get(key) > 1) {
                return false;
            }
        }
        return true;
    }
}
