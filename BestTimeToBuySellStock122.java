public class BestTimeToBuySellStock122 {

    public static void main(String args[]) {
        int prices[] = {7,6,4,3,1};
        System.out.println(maxProfit(prices));
    }

    public static int maxProfit(int[] prices) {
        int curProfit, prevProfit=0, maxProfit=0;
        int buyIndex=0;
        for(int sellIndex=1; sellIndex<prices.length; sellIndex++) {
            curProfit=prices[sellIndex]-prices[buyIndex];
            if(curProfit<0 || curProfit<=prevProfit) {
                buyIndex=sellIndex;
                prevProfit=0;
            }else if(curProfit>prevProfit){
                maxProfit=maxProfit-prevProfit+curProfit;
                prevProfit=curProfit;
            }
        }
        return maxProfit;
    }
}
