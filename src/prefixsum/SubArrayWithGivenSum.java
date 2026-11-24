package prefixsum;

import java.util.HashSet;
import java.util.Set;

public class SubArrayWithGivenSum {
    public static void main(String[] args) {
        int[] arr = {5,8,6,13,3,-1};
        System.out.println(subArrayWithSumNaive(arr,22));
        System.out.println(subArrayWithSum(arr,22));
    }

    public static boolean subArrayWithSumNaive(int[] arr, int sum){
        for(int i = 0; i < arr.length; i++){
            int currSum = 0;
            for(int j = i; j < arr.length; j++){
                currSum += arr[j];
                if(currSum == sum){return true;}
            }
        }
        return false;
    }

    public static boolean subArrayWithSum(int[] arr, int sum){
        int prefixSum = 0;
        Set<Integer> set = new HashSet<>();
        for(int i = 0; i < arr.length; i++){
            prefixSum += arr[i];
            if(prefixSum == sum){return true;}
            if(set.contains(prefixSum-sum)){return true;}
            set.add(prefixSum);
        }
        return false;
    }
}
