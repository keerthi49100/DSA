package arrays;

import java.util.ArrayList;
import java.util.Collections;

public class Leaders {
    public static void main(String[] args) {
        int arr[] = {7,10,4,3,6,5,2};
        System.out.println(leaders(arr));
    }
    static ArrayList<Integer> leaders(int arr[]){
        ArrayList<Integer> res = new ArrayList<>();
        if(arr.length == 0){return res;}
        if(arr.length == 1){
            res.add(arr[0]);
            return res;
        }
        res.add(arr[arr.length-1]);
        int max = arr[arr.length-1];
        for(int i = arr.length-2; i >= 0; i--){
            if(arr[i] > max){
                res.add(arr[i]);
                max = arr[i];
            }
        }
        Collections.reverse(res);
        return res;
    }
}
