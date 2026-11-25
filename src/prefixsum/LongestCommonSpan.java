package prefixsum;

import java.util.HashMap;
import java.util.Map;

public class LongestCommonSpan {
    public static void main(String[] args) {
        int[] arr1 = {0, 1, 0, 0, 0, 0};
        int[] arr2 = {1, 0, 1, 0, 0, 1};
        System.out.println(longestNaive(arr1,arr2));
        System.out.println(longest(arr1,arr2));
    }

    public static int longest(int[] arr1, int[] arr2){
        int[] temp = new int[arr1.length];
        for(int i = 0; i < arr1.length; i++){
            temp[i] = arr1[i] - arr2[i];
        }
        int maxLen = 0, prefixSum = 0;
        Map<Integer,Integer> map = new HashMap<>();
        for(int i = 0; i < arr1.length; i++){
            prefixSum += temp[i];
            if(prefixSum == 0){
                maxLen = i+1;
            }
            if(map.containsKey(prefixSum)){
                maxLen = Math.max(maxLen,i-map.get(prefixSum));
            }else{
                map.put(prefixSum,i);
            }
        }
        return maxLen;
    }

    public static int longestNaive(int[] arr1, int[] arr2){
        int maxLength = 0;
        for(int i = 0; i < arr1.length; i++){
            int sum1 = 0, sum2 = 0;
            for (int j = i; j < arr1.length; j++){
                sum1 += arr1[j];
                sum2 += arr2[j];
                if(sum1 == sum2){
                    maxLength = Math.max(maxLength,j -i + 1);
                }
            }
        }
        return maxLength;
    }
}
