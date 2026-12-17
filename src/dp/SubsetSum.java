package dp;

import java.util.Arrays;

public class SubsetSum {
    public static void main(String[] args) {
        SubsetSum obj = new SubsetSum();
        int[] arr = new int[]{10,20,15};
        System.out.println(obj.subsetSumRec(arr,3,35));
        int[][] memo = new int[3+1][37+1];
        for(int i = 0; i < memo.length; i++){
            Arrays.fill(memo[i],-1);
        }
        System.out.println(obj.subsetSumMemo(arr,memo,3,35));
        System.out.println(obj.subsetSumTabulation(arr,3,35));
    }

    public int subsetSumTabulation(int[] arr, int n, int sum){
        int[][] dp = new int[n+1][sum+1];
        for(int i = 0; i < dp.length; i++){
            dp[i][0] = 1;
        }
        for(int i = 1; i < dp.length; i++){
            for(int j = 1; j < dp[i].length; j++){
                dp[i][j] = dp[i-1][j];
                if(j-arr[i-1] >= 0){
                    dp[i][j] += dp[i-1][j-arr[i-1]];
                }
            }
        }
        return dp[dp.length-1][dp[0].length-1];
    }

    public int subsetSumMemo(int[] arr, int[][] memo, int n, int sum){
        if(sum < 0){return 0;}
        if(n == 0){
            if(sum == 0){
                memo[0][sum] = 1;
            }else {
                memo[0][sum] = 0;
            }
            return memo[0][sum];
        }
        if(memo[n][sum] == -1){
            int subSum1 = subsetSumMemo(arr,memo,n-1,sum);
            int subSum2 = subsetSumMemo(arr,memo,n-1,sum-arr[n-1]);
            memo[n][sum] = subSum1+subSum2;
        }
        return memo[n][sum];
    }

    public int subsetSumRec(int[] arr, int n, int sum){
        if(n == 0){return sum == 0?1:0;}
        int subSum1 = subsetSumRec(arr,n-1,sum);
        int subSum2 = subsetSumRec(arr,n-1,sum-arr[n-1]);
        return subSum1+subSum2;
    }
}
