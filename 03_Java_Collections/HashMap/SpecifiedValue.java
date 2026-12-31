import java.util.HashMap;

public class SpecifiedValue {
    public static void main(String[] args) {
        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(1, 10);
        map.put(3, 10);
        map.put(5, 10);
        map.put(2, 20);
        map.put(4, 40);

        for (int key : map.keySet()) {
            if (map.get(key) == 10) {
                System.out.println(key);
            }
        }

    }
}
