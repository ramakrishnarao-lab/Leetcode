public class BestTimeToBuySellStock121 {
    public static void main(String[] args) {

        int[] prices = {7, 1, 5, 3, 6, 4};
        System.out.println(maxProfit(prices));
    }

    private static int maxProfit(int[] prices) {
        int buy = Integer.MAX_VALUE;
        int curProfit = 0;
        int maxProfit = 0;
            for (int day=0; day<prices.length; day++) {
                buy = Math.min(buy, prices[day]);
                curProfit = (prices[day] - buy)>0 ? prices[day] - buy : 0;
                maxProfit = Math.max(maxProfit, curProfit);

            }
        return maxProfit;
    }
}
