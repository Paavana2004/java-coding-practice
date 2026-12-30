public class ShareMarket {
    public static void main(String[] args) {
        double prices[] = { 1.2, 1.5, 6.4, 3.2, 0.5, 5.7 };
        double result = getMaximumProfit(prices);
        System.out.println(result);

        double result1 = getMaximumProfit1(prices);
        System.out.println(result1);
    }

    static double getMaximumProfit(double[] prices) {
        double maxProfit = Double.MIN_VALUE;
        double currentProfit = 0;
        for (int i = 0; i < prices.length; i++) {
            for (int j = i + 1; j < prices.length; j++)
                currentProfit = prices[j] - prices[i];
            if (currentProfit > maxProfit) {
                maxProfit = currentProfit;
            }
        }
        return maxProfit;
    }

    static double getMaximumProfit1(double[] prices) {
        double lowestPrice = prices[0];
        double maximumProfit = Double.MIN_VALUE;
        double currentProfit = 0;
        for (int days = 0; days < prices.length; days++) {
            currentProfit = prices[days] - lowestPrice;
            if (currentProfit > maximumProfit) {
                maximumProfit = currentProfit;
            }
            if (lowestPrice > prices[days]) {
                lowestPrice = prices[days];
            }
        }
        return maximumProfit;
    }
}
