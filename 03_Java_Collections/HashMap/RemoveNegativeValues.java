import java.util.HashMap;
import java.util.Iterator;

public class RemoveNegativeValues {
    public static void main(String[] args) {
        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(1, -1);
        map.put(2, 2);
        map.put(3, -4);
        map.put(4, 5);
        map.put(5, 6);

        Iterator<Integer> it = map.keySet().iterator();

        while (it.hasNext()) {
            int key = it.next();

            if (map.get(key) < 0) {
                it.remove();
            }
        }
        System.out.println(map);
    }
}
