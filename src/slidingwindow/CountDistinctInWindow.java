package slidingwindow;

import java.util.HashMap;
import java.util.Map;

public class CountDistinctInWindow {
    public static void main(String[] args) {
        int[] arr = {10,10,5,3,20,5};
        printDistinct(arr,3);
    }
    public static void printDistinct(int[] arr, int k){
        Map<Integer,Integer> map = new HashMap<>();
        for(int i = 0; i < k; i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            }else{
                map.put(arr[i],1);
            }
        }
        System.out.print(map.size()+" ");
        for(int i = k; i < arr.length; i++){
            map.put(arr[i-k],map.get(arr[i-k])-1);
            if(map.get(arr[i-k]) == 0){map.remove(arr[i-k]);}
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
            System.out.print(map.size()+" ");
        }
    }
}
