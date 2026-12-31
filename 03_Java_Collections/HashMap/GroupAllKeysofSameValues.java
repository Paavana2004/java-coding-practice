import java.util.ArrayList;
import java.util.HashMap;

public class GroupAllKeysofSameValues {
    public static void main(String[] args) {
        HashMap<Integer, String> map1 = new HashMap<>();
        map1.put(1, "Apple");
        map1.put(2, "Mango");
        map1.put(3, "Banana");
        map1.put(4, "Apple");
        map1.put(5, "Apple");

        HashMap<Integer, ArrayList<Integer>> map2 = new HashMap<>();
        for (int key : map1.keySet()) {
            if (map1.containsKey(key)) {

            }
        }
    }
}
