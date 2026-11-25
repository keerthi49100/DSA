package hashing;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSubsequence {
    public static void main(String[] args) {
        int[] arr = {1,49,2,23,92,98,99,100,3,49,4,50,49,51,49,52,49,53,48};
        System.out.println(longestNaive(arr));
        System.out.println(longest(arr));
    }
    static int longest(int[] arr){
        Set<Integer> set = new HashSet<>();
        for(int a : arr){
            set.add(a);
        }
        int result = 1;
        for(Integer x : set){
            if(!set.contains(x-1)){
                int curr = 1;
                while(set.contains(x + curr)){
                    curr++;
                }
                result = Math.max(result,curr);
            }
        }
        return result;
    }
    static int longestNaive(int[] arr){
        Arrays.sort(arr);
        int count = 1, j = 1, maxLength = 1;
        while(j < arr.length){
            if(arr[j] == arr[j-1]+1){
                count++;
                maxLength = Math.max(maxLength,count);
            }else if(arr[j] != arr[j-1]){
                count = 1;
            }
            j++;
        }
        return maxLength;
    }
}
