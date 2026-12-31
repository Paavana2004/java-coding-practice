import java.util.HashMap;

public class Even {
    public static void main(String[] args) {
        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(1, 1);
        map.put(2, 2);
        map.put(3, 3);
        map.put(4, 4);
        map.put(5, 5);

        int countOfEven = 0;
        for (int key : map.keySet()) {
            if (map.get(key) % 2 == 0) {
                countOfEven++;
            }
        }
        System.out.println(countOfEven);
    }
}
