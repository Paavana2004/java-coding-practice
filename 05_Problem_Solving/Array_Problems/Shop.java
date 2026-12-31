public class Shop {
    public static void main(String[] args) {
        int shopA[] = { 100, 250, 80, 40 };
        int shopB[] = { 90, 260, 70, 45 };
        int result = getMoneySaved(shopA, shopB);
        System.out.println(result);
    }

    static int getMoneySaved(int shopA[], int[] shopB) {
        int value = 0;
        int sum = 0;
        for (int i = 0; i < shopA.length; i++) {
            for (int j = i; j == i; j++) {
                if (shopA[i] > shopB[j]) {
                    value = shopA[i] - shopB[j];
                    sum = sum + value;
                }
            }
        }
        return sum;
    }
}
