package hashing;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class DistictElements {
    public static void main(String[] args) {
        int[] arr = {1,2,92,23,49,98,49,92,98};
        System.out.println(distinctElements(arr));
    }
    public static int distinctElementsUsingSet(int[] arr){
        Set<Integer> set = Arrays.stream(arr).boxed().collect(Collectors.toSet());
        return set.size();
    }
    public static int distinctElements(int[] arr){
        int distinctCount = 0;
        for(int i = 0; i < arr.length; i++){
            boolean flag = false;
            for(int j = 0; j < i; j++){
                if(arr[j] == arr[i]){
                    flag = true;
                    break;
                }
            }
            if(!flag){
                distinctCount++;
            }
        }
        return distinctCount;
    }
}
