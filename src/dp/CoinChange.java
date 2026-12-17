package dp;

import java.util.Arrays;

public class CoinChange {
    public static void main(String[] args) {
        int[] coins = {2,5,3,6};
        System.out.println(coinChange(coins,10,0));
        System.out.println(coinChangeRec(coins,10,0));
        System.out.println(coinChangeRec(10,coins,coins.length-1));
        System.out.println(coinChange(coins,10));
        System.out.println(coinChangeTabulation(coins,10));
        int[] coin = {1,2,3};
        System.out.println(coinChange(coin,4,0));
        System.out.println(coinChangeRec(coin,4,0));
        System.out.println(coinChangeRec(4,coin,coin.length-1));
        System.out.println(coinChange(coin,4));
        System.out.println(coinChangeTabulation(coin,4));
        System.out.println(coinChange(new int[]{2, 3, 5},5,0));
        System.out.println(coinChangeRec(new int[]{2, 3, 5},5,0));
        System.out.println(coinChangeRec(5,new int[]{2, 3, 5},2));
        System.out.println(coinChange(new int[]{2, 3, 5},5));
        System.out.println(coinChangeTabulation(new int[]{2, 3, 5},5));
    }
    public static int coinChangeTabulation(int[] coins, int sum){
        int[][] dp = new int[coins.length+1][sum+1];
        for(int i = 0; i <= coins.length; i++){
            dp[i][0] = 1;
        }
        /*for(int j = 1; j <= sum; j++){
            dp[0][j] = 0;
        }*/
        for(int i = 1; i <= coins.length; i++){
            for(int j = 1; j <= sum; j++){
                if(coins[i-1] > j){
                    dp[i][j] = dp[i-1][j];
                }else{
                    dp[i][j] = dp[i-1][j] + dp[i][j-coins[i-1]];
                }
            }
        }
        return dp[coins.length][sum];
    }
    public static int coinChange(int[] coins, int sum){
        int[][] memo = new int[coins.length][sum+1];
        for(int i = 0; i < coins.length; i++){
            Arrays.fill(memo[i],-1);
        }
        return coinChangeMemo(coins,sum,memo,coins.length-1);
    }
    public static int coinChangeMemo(int[] coins, int sum, int[][] memo, int n){
        if(sum < 0){
            return 0;
        }else if(n == -1){
            return 0;
        } else if(memo[n][sum] == -1){
            if(sum == 0){
                memo[n][sum] = 1;
            }else {
                memo[n][sum] = coinChangeMemo(coins,sum-coins[n],memo,n) + coinChangeMemo(coins,sum,memo,n-1);
            }
        }
        return memo[n][sum];
    }
    public static int coinChangeRec(int sum, int[] coins,int n){
        if(sum == 0){
            return 1;
        }
        if(sum < 0){return 0;}
        if(n == -1){return 0;}
        return coinChangeRec(sum-coins[n],coins,n) + coinChangeRec(sum,coins,n-1);
    }
    public static int coinChangeRec(int[] coins, int sum, int index){
        if(sum == 0){
            return 1;
        }
        if(sum < 0){return 0;}
        if(index == coins.length){return 0;}
        return coinChangeRec(coins,sum-coins[index],index) + coinChangeRec(coins,sum,index+1);
    }
    public static int coinChange(int[] coins, int sum, int index){
        if(sum == 0){
            return 1;
        }
        if(sum < 0){return 0;}
        int res = 0;
        for(int i = index; i < coins.length; i++){
            res += coinChange(coins,sum-coins[i],i);
        }
        return res;
    }
}
