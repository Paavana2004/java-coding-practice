import java.util.HashMap;

public class IncreasePrice {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();

        map.put("Pen", 10);
        map.put("Pencil", 20);
        map.put("Book", 45);
        map.put("Rapper", 5);
        map.put("Crayons", 219);

        for (String key : map.keySet()) {
            map.put(key, map.get(key) + 10);
        }
        System.out.println(map);
    }
}
