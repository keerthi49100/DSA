package arrays;

import java.util.Arrays;

public class MaxDifference {
    public static void main(String[] args) {
        int[] arr = {2,3,10,6,4,8,1};
        System.out.println(maxDiffNaive(arr));
        System.out.println(maxDiff(arr));
    }
    static int maxDiffNaive(int[] arr){
        int maxDiff = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++){
            for(int j = i + 1; j < arr.length; j++){
                int diff = arr[j] - arr[i];
                maxDiff = Math.max(maxDiff,diff);
            }
        }
        return maxDiff;
    }
    static int maxDiff(int[] arr){
        if(arr.length == 0){return Integer.MIN_VALUE;}
        int res = arr[1] - arr[0], min = arr[0];
        for(int i = 1; i < arr.length; i++){
            res = Math.max(res,arr[i]-min);
            min = Math.min(min,arr[i]);
        }
        return res;
    }
}
