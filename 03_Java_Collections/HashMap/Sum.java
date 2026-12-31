import java.util.HashMap;

class Sum {
    public static void main(String[] args) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(1, 20);
        map.put(2, 30);
        map.put(3, 40);
        map.put(4, 50);

        int sum = 0;

        for (int key : map.keySet()) {
            sum = sum + map.get(key);
        }
        System.out.println(sum);
        int avg = sum / map.size();
        System.out.println(avg);
    }
}