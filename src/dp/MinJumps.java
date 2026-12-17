package dp;

import java.util.Arrays;

public class MinJumps {
    public static void main(String[] args) {
        System.out.println(minJumpsRec(new int[]{1,3,5,8,9,2,6,7,6,8,9},11));
        int[] memo = new int[12];
        Arrays.fill(memo,-1);
        System.out.println(minJumpsMemo(new int[]{1,3,5,8,9,2,6,7,6,8,9},memo,11));
        System.out.println(minJumpsTabulation(new int[]{1,3,5,8,9,2,6,7,6,8,9}));
    }

    public static int minJumpsTabulation(int[] arr){
        if(arr[0] == 0){return -1;}
        int[] dp = new int[arr.length];
        Arrays.fill(dp,Integer.MAX_VALUE);
        dp[0] = 0;
        for(int i = 0; i < dp.length; i++){
            for(int j = 1; j <= arr[i] && i+j < dp.length; j++){
                if(dp[i] != Integer.MAX_VALUE) {
                    dp[i + j] = Math.min(dp[i + j], dp[i] + 1);
                }
            }
        }
        return dp[dp.length-1];
    }

    public static int minJumpsMemo(int[] arr, int[] memo, int n){
        if(n == 1){return 0;}
        if(memo[n] == -1){
            int res = Integer.MAX_VALUE;
            for(int i = 0; i < n-1; i++){
                if(i+arr[i] >= n-1) {
                    int subRes = minJumpsMemo(arr, memo, i + 1);
                    if (subRes != Integer.MAX_VALUE) {
                        res = Math.min(res, subRes + 1);
                    }
                }
            }
            memo[n] = res;
        }
        return memo[n];
    }

    public static int minJumpsRec(int[] arr, int n){
        if(n == 1){return 0;}
        int res = Integer.MAX_VALUE;
        for(int i = 0; i < n-1; i++){
            if(i+arr[i] >= n-1){
                int subRes = minJumpsRec(arr,i+1);
                if(subRes != Integer.MAX_VALUE) {
                    res = Math.min(res, subRes+1);
                }
            }
        }
        return res;
    }
}
