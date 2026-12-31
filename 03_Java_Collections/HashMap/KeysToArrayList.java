import java.util.ArrayList;
import java.util.HashMap;

public class KeysToArrayList {
    public static void main(String[] args) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(1, 1);
        map.put(2, 2);
        map.put(3, 3);
        map.put(40, 4);

        ArrayList<Integer> array = new ArrayList<>();
        for (int key : map.keySet()) {
            array.add(key);
        }
        System.out.println(array);
    }
}
