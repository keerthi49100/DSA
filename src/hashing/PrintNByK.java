package hashing;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class PrintNByK {
    public static void main(String[] args) {

    }
    static void printNByK(int[] arr, int k){
        int n = arr.length;
        Map<Integer,Integer> map = new HashMap<>();
        for(int a : arr){
            map.put(a,map.getOrDefault(a,0)+1);
        }
        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            if(entry.getValue() > n/k){
                System.out.print(entry.getKey()+" ");
            }
        }
    }
    static void printNByKNaive(int[] arr, int k){
        Arrays.sort(arr);
        int n = arr.length;
        int i = 1, count = 1;
        while(i < n){
            while(i < n && arr[i] == arr[i-1]){
                count++;
                i++;
            }
            if(count > n/k){
                System.out.print(arr[i-1]+" ");
            }
            i++;
            count = 1;
        }
    }
}
