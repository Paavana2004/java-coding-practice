import java.util.HashMap;

public class Copy {
    public static void main(String[] args) {
        HashMap<Integer, Integer> map1 = new HashMap<>();
        map1.put(1, 10);
        map1.put(2, 30);
        map1.put(3, 30);
        map1.put(4, 40);
        map1.put(5, 50);

        HashMap<Integer, Integer> map2 = new HashMap<>();
        map2.putAll(map1);

        System.out.println(map1);
        System.out.println(map2);
    }
}
