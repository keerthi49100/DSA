package recursion;

import java.util.Arrays;

public class SelectionSort {
    public static void main(String[] args) {
        int arr[] = {47, 23,98,49,92, 109};
        //selectionSort(arr,arr.length-1,0,0);
        selectionSort(arr);
        System.out.println(Arrays.toString(arr));
    }
    public static void selectionSort(int arr[], int i, int j, int maxIndex){
        if(i == 0){return;}
        if(i >= j){
            if(arr[j] >= arr[maxIndex]){
                maxIndex = j;
            }
            selectionSort(arr,i,j+1,maxIndex);
        }else{
            int temp = arr[maxIndex];
            arr[maxIndex] = arr[i];
            arr[i] = temp;
            selectionSort(arr,i-1,0,0);
        }
    }
    public static void selectionSort(int arr[]){
        int maxIndex = 0;
        for(int i = arr.length-1; i >= 0; i--){
            for(int j = 0; j <= i; j++){
                if(arr[j] >= arr[maxIndex]){
                    maxIndex = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[maxIndex];
            arr[maxIndex] = temp;
            maxIndex = 0;
        }
    }
}
