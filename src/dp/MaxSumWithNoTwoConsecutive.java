package dp;

import java.util.Arrays;

public class MaxSumWithNoTwoConsecutive {

    public static void main(String[] args) {
        MaxSumWithNoTwoConsecutive obj = new MaxSumWithNoTwoConsecutive();
        int[] arr = {10,5,15,20};
        System.out.println(obj.maxSum(arr, arr.length));
        int[] memo = new int[arr.length+1];
        Arrays.fill(memo,-1);
        System.out.println(obj.maxSumMemo(arr,memo,arr.length));
        System.out.println(obj.maxSumTabulation(arr,arr.length));
        System.out.println(obj.maxSumEfficient(arr,arr.length));
    }

    public int maxSum(int[] arr, int n){
        if(n == 1){return arr[0];}
        if(n == 2){return Math.max(arr[0],arr[1]);}
        return Math.max(maxSum(arr,n-1),maxSum(arr,n-2)+arr[n-1]);
    }

    public int maxSumMemo(int[] arr, int[] memo, int n){
        if(n == 1){
            memo[1] = arr[0];
            return arr[0];
        }
        if(n == 2){
            memo[2] = Math.max(arr[0],arr[1]);
            return memo[2];
        }
        if(memo[n] == -1){
            memo[n] = Math.max(maxSumMemo(arr,memo,n-1),maxSumMemo(arr,memo,n-2)+arr[n-1]);
        }
        return memo[n];
    }

    public int maxSumTabulation(int[] arr, int n){
        int[] dp = new int[arr.length+1];
        dp[1] = arr[0];
        dp[2] = Math.max(arr[0],arr[1]);
        for(int i = 3; i <= n; i++){
            dp[i] = Math.max(dp[i-1],dp[n-2]+arr[i-1]);
        }
        return dp[n];
    }

    public int maxSumEfficient(int[] arr, int n){
        if(n == 1){return arr[0];}
        int prev_prev = arr[0], prev = Math.max(arr[0],arr[1]);
        int res = prev;
        for(int i = 3; i <= n; i++){
            res = Math.max(prev,prev_prev+arr[i-1]);
            prev_prev = prev;
            prev = res;
        }
        return res;
    }
}
