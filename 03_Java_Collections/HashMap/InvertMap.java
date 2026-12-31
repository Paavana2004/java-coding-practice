import java.util.HashMap;

public class InvertMap {
    public static void main(String[] args) {
        HashMap<Integer, String> map1 = new HashMap<>();
        map1.put(1, "Apple");
        map1.put(2, "PineApple");
        map1.put(3, "Banana");
        map1.put(4, "Apple");
        System.out.println(map1);

        HashMap<String, Integer> map2 = new HashMap<>();
        for (int key : map1.keySet()) {
            String value = map1.get(key);
            map2.put(value, key);
        }
        System.out.println(map2);
    }
}
