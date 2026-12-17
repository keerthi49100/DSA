package dp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MaximumLengthBitonicSubsequence {

    public static void main(String[] args) {
        MaximumLengthBitonicSubsequence obj = new MaximumLengthBitonicSubsequence();
        System.out.println(obj.maximumLengthBitonicSequence(new int[]{1,2,5,3,2}));
        System.out.println(obj.longestBitonicSequence(new int[]{1,2,5,3,2}));
    }

    public static int longestBitonicSequence(int[] nums) {
        int n = nums.length;
        if (n == 0) return 0;

        int[] inc = new int[n];
        int[] dec = new int[n];

        // 1. Compute LIS from left to right
        List<Integer> tails = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int idx = lowerBound(tails, nums[i]);
            if (idx == tails.size()) {
                tails.add(nums[i]);
            } else {
                tails.set(idx, nums[i]);
            }
            inc[i] = idx + 1;
        }

        // 2. Compute LIS from right to left (LDS)
        tails.clear();
        for (int i = n - 1; i >= 0; i--) {
            int idx = lowerBound(tails, nums[i]);
            if (idx == tails.size()) {
                tails.add(nums[i]);
            } else {
                tails.set(idx, nums[i]);
            }
            dec[i] = idx + 1;
        }

        // 3. Find the maximum bitonic length
        int maxLen = 0;
        for (int i = 0; i < n; i++) {
            // Note: Depending on problem constraints, if strictly increasing
            // AND strictly decreasing parts are both required (length > 1),
            // add: if (inc[i] > 1 && dec[i] > 1)
            maxLen = Math.max(maxLen, inc[i] + dec[i] - 1);
        }

        return maxLen;
    }

    // Standard lower_bound: first index where tails.get(idx) >= target
    private static int lowerBound(List<Integer> tails, int target) {
        int left = 0, right = tails.size();
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (tails.get(mid) < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    public int maximumLengthBitonicSequence(int[] arr){
        int[] lis = new int[arr.length], lds = new int[arr.length];
        lis[0] = 1;lds[arr.length-1] = 1;
        for(int i = 1; i < arr.length; i++){
            lis[i] = 1;
            for(int j = 0; j < i; j++){
                if(arr[j] < arr[i]){
                    lis[i] = Math.max(lis[i],lis[j]+1);
                }
            }
            lds[arr.length-i] = 1;
            for(int j = arr.length-1; j >= arr.length-i; j--){
                if(arr[j] < arr[arr.length-i]){
                    lds[arr.length-i] = Math.max(lds[arr.length-i],lds[j]+1);
                }
            }
        }
        lds[0] = 1;
        for(int j = arr.length-1; j >= 0; j--){
            if(arr[j] < arr[0]){
                lds[0] = Math.max(lds[0],lds[j]+1);
            }
        }
        int maxLength = 0;
        for(int i = 0; i < lis.length; i++){
            if(lis[i] > 1 && lds[i] > 1) {
                maxLength = Math.max(maxLength, lis[i] + lds[i] - 1);
            }
        }
        return maxLength;
    }
}
