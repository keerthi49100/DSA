package dp;

import java.util.Arrays;

public class Knapsack01 {

    public static void main(String[] args) {
        Knapsack01 kp = new Knapsack01();
        int[] wt = {1,3,4,5};
        int[] val = {1,4,5,7};
        System.out.println(kp.knapsackRec(wt,val,7));
        System.out.println(kp.knapsackMemo(wt,val,7));
        System.out.println(kp.knapsack(wt,val,7));
    }

    public int knapsack(int[] wt, int[] val, int weight){
        int[][] dp = new int[wt.length+1][weight+1];
        for(int i = 0; i < dp.length; i++){
            for(int j = 0; j < dp[i].length; j++){
                if(i == 0 || j == 0){
                    dp[i][j] = 0;
                }else{
                    if(j < wt[i-1]){
                        dp[i][j] = dp[i-1][j];
                    }else{
                        dp[i][j] = Math.max(val[i-1] + dp[i-1][j-wt[i-1]], dp[i-1][j]);
                    }
                }
            }
        }
        return dp[dp.length-1][dp[0].length-1];
    }

    public int knapsackMemo(int[] wt, int[] val, int weight){
        int[][] memo = new int[wt.length][weight+1];
        for(int i = 0; i < wt.length; i++){
            Arrays.fill(memo[i],-1);
        }
        return knapsackMemo(wt,val,memo,wt.length-1,weight);
    }

    public int knapsackMemo(int[] wt, int[] val, int[][] memo, int index, int weight){
        if(index < 0 || weight == 0){
            return 0;
        }
        if(memo[index][weight] == -1) {
            int including = 0;
            if (weight - wt[index] >= 0) {
                including = val[index] + knapsackMemo(wt, val, memo, index - 1, weight - wt[index]);
            }
            int excluding = knapsackMemo(wt, val, memo, index - 1, weight);
            memo[index][weight] = Math.max(including,excluding);
        }
        return memo[index][weight];
    }

    public int knapsackRec(int[] wt, int[] val, int weight){
        return knapsackRec(wt,val,wt.length-1, weight);
    }

    public int knapsackRec(int[] wt, int[] val, int index, int weight){
        if(index < 0 || weight == 0){
            return 0;
        }
        int including = 0;
        if(weight-wt[index] >= 0){
           including = val[index] + knapsackRec(wt,val,index-1,weight-wt[index]);
        }
        return Math.max(including,knapsackRec(wt,val,index-1,weight));
    }
}
