package arrays;

import java.util.Arrays;

public class MoveZeros {
    public static void main(String[] args) {
        int arr[] = {0,23,0,49,0, 92,98,0};
        System.out.println(Arrays.toString(moveZeros(arr)));
    }
    static int[] moveZeros(int arr[]){
        int count = 0, j = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == 0){
                count++;
            }
        }
        int i = 0;
        while(i < arr.length){
            if(arr[i] != 0){
                arr[j++] = arr[i++];
            }else{
                i++;
            }
        }
        count = arr.length-count;
        for(;count<arr.length;count++){
            arr[count] = 0;
        }
        return arr;
    }
}
