package prefixsum;


import java.util.HashMap;
import java.util.Map;

public class LongestOnesAndZeros {
    public static void main(String[] args) {
        int[] arr = {0,0,1,1,1,0,1,1,0,0,1,0,1,0,1,1,0};
        System.out.println(longestNaive(arr));
        System.out.println(longest(arr));
    }
    public static int longestNaive(int[] arr){
        int maxLength = 0;
        for(int i = 0; i < arr.length; i++){
            int count = 0;
            for(int j = i; j < arr.length; j++){
                if(arr[j] == 0){
                    count++;
                }else{
                    count--;
                }
                if(count == 0){
                    maxLength = Math.max(maxLength,j-i+1);
                }
            }
        }
        return maxLength;
    }
    public static int longest(int[] arr) {
        Map<Integer,Integer> map = new HashMap<>();
        int prefixSum = 0, maxLength = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == 0){
                prefixSum += 1;
            }else{
                prefixSum -= 1;
            }
            if(prefixSum == 0){
                maxLength = i + 1;
            }
            if(map.containsKey(prefixSum)){
                maxLength = Math.max(maxLength,i-map.get(prefixSum));
            }else{
                map.put(prefixSum,i);
            }
        }
        return maxLength;
    }
}
