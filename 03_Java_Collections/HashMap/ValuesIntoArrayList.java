import java.util.ArrayList;
import java.util.HashMap;

public class ValuesIntoArrayList {
    public static void main(String[] args) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(1, 1);
        map.put(2, 20);
        map.put(3, 3);
        map.put(4, 4);

        ArrayList<Integer> array = new ArrayList<>();
        for (int key : map.keySet()) {
            array.add(map.get(key));
        }

        System.out.println(array);
    }
}
