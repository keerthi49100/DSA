package arrays;

import java.util.ArrayList;

public class MinGroupFlipsToMakeSame {
    public static void main(String[] args) {
        int[] arr = {1,1,0,0,0,1,0};
        minGroupFlips(arr);
    }
    static void minGroupFlips(int[] arr){
        if(arr.length <= 1){return;}
        if(arr[0] == arr[arr.length-1]){
            if(arr[0] == 1){
                flip(arr,0);
            }else{
                flip(arr,1);
            }
        }else{
            flip(arr,0);
        }
    }
    static void flip(int[] arr, int value){
        boolean foundFirst = false;
        ArrayList<Integer> result = new ArrayList<>();
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == value){
                if(!foundFirst){
                    result.add(i);
                    foundFirst = true;
                }
                if(value == 0){
                    arr[i] = 1;
                }else{
                    arr[i] = 0;
                }
            }else{
                if(foundFirst){
                    result.add(i-1);
                }
                foundFirst = false;
            }
        }
        if(result.size()%2 != 0){
            result.add(arr.length-1);
        }
        System.out.println(result);
    }
}
