package prefixsum;

import java.util.HashMap;
import java.util.Map;

public class LongestSubArrayGivenSum {
    public static void main(String[] args) {
        int[] arr = {8,3,1,5,6,-6,4};
        System.out.println(longest(arr,4));
    }
    public static int longest(int[] arr, int sum){
        int prefixSum = 0, maxLength = 0;
        Map<Integer,Integer> map = new HashMap<>();
        for(int i = 0; i < arr.length; i++){
            prefixSum += arr[i];
            if(prefixSum == sum){
                maxLength = i + 1;
            }else if(map.containsKey(prefixSum-sum)){
                maxLength = Math.max(maxLength,i-map.get(prefixSum-sum));
            }
            if(!map.containsKey(prefixSum)){
                map.put(prefixSum,i);
            }
        }
        return maxLength;
    }
}
