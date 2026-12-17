package dp;

import java.util.Arrays;

public class MinimumCoinsToMakeAValue {

    public static void main(String[] args) {
        int[] coins = {25,10,5};
        MinimumCoinsToMakeAValue mc = new MinimumCoinsToMakeAValue();
        System.out.println(mc.getMinRec(coins,30));
        System.out.println(mc.getMinMemo(coins,30));
        System.out.println(mc.getMin(coins,30));
    }

    public int getMin(int[] coins, int value){
        int[] dp = new int[value+1];
        Arrays.fill(dp,Integer.MAX_VALUE);
        dp[0] = 0;
        for(int i = 1; i < dp.length; i++){
            for(int j = 0; j < coins.length; j++){
                if(coins[j] <= i){
                    int subResult = dp[i-coins[j]];
                    if(subResult != Integer.MAX_VALUE) {
                        dp[i] = Math.min(subResult+1, dp[i]);
                    }
                }
            }
        }
        return dp[value];
    }

    public int getMinMemo(int[] coins, int value){
        int[] memo = new int[value+1];
        for(int i = 0; i < memo.length; i++){
            Arrays.fill(memo,-1);
        }
        return getMinMemo(coins,memo,value);
    }

    public int getMinMemo(int[] coins, int[] memo, int value){
        if(value == 0){return 0;}
        if(memo[value] == -1){
            int res = Integer.MAX_VALUE;
            for(int i = 0; i < coins.length; i++){
                if(coins[i] <= value){
                    int subRes = getMinMemo(coins,memo,value-coins[i]);
                    if(subRes != Integer.MAX_VALUE){
                        res = Math.min(res,subRes+1);
                    }
                }
            }
            memo[value] = res;
        }
        return memo[value];
    }

    public int getMinRec(int[] coins, int value){
        int res = getMinRec(coins,coins.length-1,value);
        return res == Integer.MAX_VALUE?-1:res;
    }
    public int getMinRec(int[] coins, int n, int value){
        if(value == 0){return 0;}
        int res = Integer.MAX_VALUE;
        for(int i = 0; i <= n; i++){
            if(coins[i] <= value){
                int subRes = getMinRec(coins,n,value-coins[i]);
                if(subRes != Integer.MAX_VALUE){
                    res = Math.min(res,subRes+1);
                }
            }
        }
        return res;
    }
}
