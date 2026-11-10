package arrays;

import java.util.HashMap;
import java.util.Map;

public class MajorityElement {
    public static void main(String[] args) {
        int[] arr = {6,8,4,8,8};
        System.out.println(majorityElementNaive(arr));
        System.out.println(majorityElementUsingHashing(arr));
        System.out.println(majorityElement(arr));
    }
    static int majorityElement(int[] arr){
        int res = 0, count = 1;
        for(int i = 1; i < arr.length; i++){
            if(arr[res] == arr[i]){
                count++;
            }else{
                count--;
            }
            if(count == 0){res = i;count = 1;}
        }
        count = 0;
        for(int a : arr){
            if(arr[res] == a){count++;}
        }
        if(count > arr.length/2){
            return res;
        }else{
            return -1;
        }
    }
    static int majorityElementUsingHashing(int[] arr){
        Map<Integer,Integer> map = new HashMap<>();
        for(int a : arr){
            map.put(a,map.getOrDefault(a,0)+1);
        }
        for(int i = 0; i < arr.length; i++){
            if(map.get(arr[i]) > arr.length/2){
                return i;
            }
        }
        return -1;
    }
    static int majorityElementNaive(int[] arr){
        int n = arr.length;
        for(int i = 0; i < n; i++){
            int count = 1;
            for(int j = i+1; j < n; j++){
                if(arr[i] == arr[j]){
                    count++;
                }
                if(count > n/2){
                    return i;
                }
            }
        }
        return -1;
    }
}
