import java.util.HashMap;

public class Minimum {
    public static void main(String[] args) {
        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(1, 20);
        map.put(2, 76);
        map.put(3, 14);
        map.put(4, 7);
        map.put(5, 50);

        int min = Integer.MAX_VALUE;
        for (int key : map.keySet()) {
            if (map.get(key) < min) {
                min = map.get(key);
            }
        }
        System.out.println(min);
    }
}
