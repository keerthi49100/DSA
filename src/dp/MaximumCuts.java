package dp;

import java.util.Arrays;

public class MaximumCuts {

    public static void main(String[] args) {
        MaximumCuts obj = new MaximumCuts();
        System.out.println(obj.maxCuts(5,2,2,3));
        int[] memo = new int[6];
        Arrays.fill(memo,Integer.MIN_VALUE);
        System.out.println(obj.maxCutsMemo(5,memo,2,2,3));
        System.out.println(obj.maxCutsTabulation(5,2,2,3));
    }

    public int maxCuts(int n, int a, int b, int c){
        if(n < 0){return -1;}
        if(n == 0){return 0;}
        int res = Math.max(maxCuts(n-a,a,b,c),Math.max(maxCuts(n-b,a,b,c),maxCuts(n-c,a,b,c)));
        if(res < 0){return res;}
        return res+1;
    }

    public int maxCutsMemo(int n, int[] memo, int a, int b, int c){
        if(n < 0){return -1;}
        if(n == 0){memo[0] = 0;return 0;}
        if(memo[n] == Integer.MIN_VALUE){
            memo[n] = Math.max(maxCutsMemo(n-a,memo,a,b,c),Math.max(maxCutsMemo(n-b,memo,a,b,c),maxCutsMemo(n-c,memo,a,b,c)));
            if(memo[n] == -1){
                return memo[n];
            }else{
                memo[n]++;
            }
        }
        return memo[n];
    }

    public int maxCutsTabulation(int n, int a, int b, int c){
        int[] dp = new int[n+1];
        for(int i = 1; i <= n; i++){
            dp[i] = -1;
            if(i-a >= 0){
                dp[i] = Math.max(dp[i],dp[i-a]);
            }
            if(i-b >= 0){
                dp[i] = Math.max(dp[i],dp[i-b]);
            }
            if(i-c >= 0){
                dp[i] = Math.max(dp[i],dp[i-c]);
            }
            if(dp[i] != -1){
                dp[i]++;
            }
        }
        return dp[n];
    }
}
