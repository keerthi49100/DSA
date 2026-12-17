package dp;

import java.util.Arrays;

public class TotalWaysToASum {

    public static void main(String[] args) {
        System.out.println(totalWays(new int[]{1,1,1,1,1},3));
        System.out.println(totalWaysMemo(new int[]{1,1,1,1,1},3));
    }
    public static int totalWaysMemo(int[] arr, int target) {
        // code here
        int sum = 0;
        for(int x : arr){
            sum += x;
        }
        if(target > sum || target < -sum){return 0;}
        int[][] memo = new int[arr.length][2*sum+1];
        for(int i = 0; i < memo.length; i++) {
            Arrays.fill(memo[i], -1);
        }
        int result = totalWaysMemo(arr,0,0,target,sum,memo);
        return result;
    }
    public static int totalWaysMemo(int[] arr, int index, int sum, int target,  int offset, int[][] memo) {
        int n = arr.length;
        if(index == n){
            return sum == target?1:0;
        }
        if(memo[index][sum+offset] == -1){
            int add = totalWaysMemo(arr,index+1,sum+arr[index],target,offset,memo);
            int subtract = totalWaysMemo(arr,index+1,sum-arr[index],target,offset,memo);
            memo[index][sum+offset] = add + subtract;
        }
        return memo[index][sum+offset];
    }
    public static int totalWays(int[] arr, int target) {
        // code here
        return totalWays(arr,target,arr.length-1);
    }
    public static int totalWays(int[] arr, int target, int index) {
        if(index < -1){
            return 0;
        }
        if(target == 0 && index == -1){
            return 1;
        }
        if(index == -1){
            return 0;
        }
        return totalWays(arr,target+arr[index],index-1) + totalWays(arr,target-arr[index],index-1);
    }
}
