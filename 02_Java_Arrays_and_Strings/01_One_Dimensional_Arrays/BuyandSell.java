public class BuyandSell {
    public static void main(String[] args) {
        int prices[] = { 7, 6, 4, 3, 1 };

        int value = maxProfit(prices);
        System.out.println(value);
    }

    static int maxProfit(int[] prices) {
        int maxProfit = 0;
        for (int i = 0; i < prices.length; i++) {
            for (int j = i + 1; j < prices.length; j++) {
                int buyingPrice = prices[i];
                int sellingPrice = prices[j];
                int currentProfit = sellingPrice - buyingPrice;
                if (currentProfit > 0) {
                    if (maxProfit < currentProfit) {
                        maxProfit = currentProfit;
                    }
                }
            }
        }
        return maxProfit;
    }
}