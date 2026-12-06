package greedy;

import java.util.Arrays;
import java.util.Collections;

public class MinCoins {
    public static void main(String[] args) {
        int[] coins= {5,10,2,1};
        int amount = 57;
        System.out.println(minCoins(coins,amount));
    }
    public static int minCoins(int[] coins, int amount){
        Arrays.sort(coins);
        int start = 0, end = coins.length-1;
        while(start < end){
            int temp = coins[start];
            coins[start] = coins[end];
            coins[end] = temp;
            start++;
            end--;
        }
        int minCoins = 0;
        for(int i = 0; i < coins.length; i++){
            if(coins[i] <= amount){
                int c = amount/coins[i];
                minCoins += c;
                amount -= coins[i]*c;
            }
            if(amount == 0){break;}
        }
        return minCoins;
    }
}
