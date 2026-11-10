package arrays;

public class StockBuySell {
    public static void main(String[] args) {
        int[] price = {1,5,3,8,12};
        System.out.println(maxProfitNaive(price,0,price.length-1));
        System.out.println(maxProfit(price));
    }
    public static int maxProfitNaive(int[] price, int start, int end){
        if(start >= end){return 0;}
        int profit = 0;
        for(int i = start ; i < end; i++){
            for(int j = i +1; j <= end; j++){
                if(price[j] > price[i]){
                    int currProfit = price[j] - price[i] + maxProfitNaive(price,start,i-1) + maxProfitNaive(price,j+1,end);
                    profit = Math.max(profit,currProfit);
                }
            }
        }
        return profit;
    }
    public static int maxProfit(int[] price){
        int profit = 0;
        for(int i = 1; i < price.length; i++){
            if(price[i] > price[i-1]){
                profit += (price[i]-price[i-1]);
            }
        }
        return profit;
    }
}
