package prefixsum;

import java.util.HashSet;
import java.util.Set;

public class SubArrayZeroSum {
    public static void main(String[] args) {
        int[] arr = {1,4,13,-3,-10,5};
        System.out.println(isSubArrayZeroSum(arr));
        System.out.println(isSubArrayZeroSumNaive(arr));
    }
    public static boolean isSubArrayZeroSumNaive(int[] arr){
        for(int i = 0; i < arr.length; i++){
            int currSum = 0;
            for(int j = i; j < arr.length; j++){
                currSum += arr[j];
                if(currSum == 0){return true;}
            }
        }
        return false;
    }
    public static boolean isSubArrayZeroSum(int[] arr){
        int prefixSum = 0;
        if(arr[0] == 0){return true;}
        Set<Integer> set = new HashSet<>();
        for(int i = 0; i < arr.length; i++){
            prefixSum +=  arr[i];
            if(prefixSum == 0){return true;}
            if(set.contains(prefixSum)){
                return true;
            }
            set.add(prefixSum);
        }
        return false;
    }
}
