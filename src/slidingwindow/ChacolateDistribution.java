package slidingwindow;

import java.util.Arrays;

public class ChacolateDistribution {
    public static void main(String[] args) {
        int[] arr = {7,3,2,4,9,12,56};
        System.out.println(minDif(arr,3));
    }
    public static int minDif(int[] arr, int m){
        if(m > arr.length){return -1;}
        Arrays.sort(arr);
        int minDiff = arr[m-1] - arr[0];
        for(int i = 1; i < arr.length-m+1; i++){
            minDiff = Math.min(minDiff,arr[i+m-1]-arr[i]);
        }
        return minDiff;
    }
}
