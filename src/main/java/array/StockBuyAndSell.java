package array;

public class StockBuyAndSell {
    static void main() {
       /** Input: prices[] = [7, 10, 1, 3, 6, 9, 2]
        Output: 8
        Explanation: Buy for price 1 and sell for price 9.
        **/
       int[] prices = {7, 10, 1, 3, 6, 9, 2};
       int min = prices[0];
       int maxProfit = 0;

       for (int i = 1; i < prices.length; i++) {
           if (prices[i] < min) {
               min = prices[i];
           } else if (prices[i] - min > maxProfit) {
               maxProfit = prices[i] - min;
           }
       }
        System.out.println("maxProfit "+maxProfit);
    }
}
