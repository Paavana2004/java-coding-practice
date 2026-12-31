import java.util.HashMap;

public class MergeTwoHashmaps {
    public static void main(String[] args) {
        HashMap<Integer, Integer> map1 = new HashMap<>();
        map1.put(1, 10);
        map1.put(2, 20);
        map1.put(3, 30);
        map1.put(4, 40);

        HashMap<Integer, Integer> map2 = new HashMap<>();
        map2.put(2, 200);
        map2.put(3, 300);
        map2.put(5, 400);

        // map1.putAll(map2);
        for (int key : map2.keySet()) {
            if (map1.containsKey(key)) {
                map1.put(key, map1.get(key) + map2.get(key));
            } else {
                map1.put(key, map2.get(key));
            }
        }

        System.out.println(map1);
    }
}
