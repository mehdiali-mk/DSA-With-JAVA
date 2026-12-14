public class _34_Stock_Buy_And_Sell {

    public static int maxProfit(int[] prices) {
        // Code here
        if (prices == null || prices.length == 0) {
            return -1;
        }

        int minPrice = prices[0];
        int totalProfit = 0;

        for (int i = 1; i < prices.length; i++) {
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            } else {
                int currentProfit = prices[i] - minPrice;
                totalProfit = Math.max(totalProfit, currentProfit);
            }
        }

        return totalProfit;
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 1, 3, 6, 9, 11 };

        System.out.println(maxProfit(myArray));
    }
}
