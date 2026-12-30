public class discount {
    public static void main(String[] args) {
        int array[] = { 400, 350, 450 };
        int amount = discountofclothes(array);
        System.out.println(amount);
    }

    static int discountofclothes(int array[]) {
        int total = 0;
        int discount = 10;
        int amount = 0;
        for (int i = 0; i < array.length; i++) {
            total = total + array[i];
        }
        if (total > 1000) {
            discount = (total * discount) / 100;
        }
        amount = total - discount;
        return amount;
    }
}
