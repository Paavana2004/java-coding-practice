import java.util.HashMap;

public class CommonKeysInTwoMaps {
    public static void main(String[] args) {
        HashMap<Integer, Integer> map1 = new HashMap<>();

        map1.put(1, 1);
        map1.put(2, 2);
        map1.put(3, 3);
        map1.put(4, 4);
        map1.put(5, 5);

        HashMap<Integer, Integer> map2 = new HashMap<>();

        map2.put(1, 1);
        map2.put(6, 2);
        map2.put(3, 3);
        map2.put(7, 4);
        map2.put(5, 5);

        for (int key : map2.keySet()) {
            if (map1.containsKey(key)) {
                System.out.println(key);
            }
        }
    }
}
