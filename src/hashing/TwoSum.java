package hashing;

import java.util.HashSet;
import java.util.Set;

public class TwoSum {
    public static void main(String[] args) {
        int[] arr = {8,3,4,9};
        System.out.println(twoSumNaive(arr,13));
        System.out.println(twoSum(arr,13));
    }
    public static boolean twoSumNaive(int[] arr, int sum){
        for(int i = 0; i < arr.length; i++){
            for(int j = i +1; j < arr.length; j++){
                if(arr[i]+arr[j] == sum){
                    return true;
                }
            }
        }
        return false;
    }
    public static boolean twoSum(int[] arr, int sum){
        Set<Integer> set = new HashSet<>();
        for(int i = 0; i < arr.length; i++){
            if(set.contains(sum - arr[i])){
                return true;
            }
            set.add(arr[i]);
        }
        return false;
    }
}
