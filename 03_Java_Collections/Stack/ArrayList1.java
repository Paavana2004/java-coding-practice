import java.util.ArrayList;
import java.util.Stack;

public class ArrayList1 {
    public static void main(String[] args) {
        int array[] = { 10, 20, 30, 40, 50 };
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (int i = 0; i < array.length; i++) {
            arrayList.add(array[i]);
        }
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < arrayList.size(); i++) {
            stack.push(arrayList.get(i));
        }

        System.out.println(stack);
    }
}
