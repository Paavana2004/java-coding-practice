import java.util.HashMap;

public class ExceedThreshold {
    public static void main(String[] args) {
        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(1, 10);
        map.put(2, 20);
        map.put(3, 30);
        map.put(4, 40);
        map.put(5, 50);

        int threshold = 25;
        int count = 0;
        for (int key : map.keySet()) {
            if (map.get(key) > threshold) {
                count++;
            }
        }
        System.out.println(count);
    }
}
