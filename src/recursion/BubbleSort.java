package recursion;

import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
        int arr[] = {23,92,98,49, 97, 96, 109, 49};
        //bubblesort(arr,arr.length-1, 0);
        bubbleSort(arr);
        System.out.print(Arrays.toString(arr));
    }
    public static void bubblesort(int arr[], int i, int j){
        if(i == 0){return;}
        if(i > j) {
            if (arr[j] > arr[j + 1]) {
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
            bubblesort(arr, i, j + 1);
        }
        bubblesort(arr,i-1,0);
    }

    public static void bubbleSort(int arr[]){
        for(int i = arr.length-1; i >= 0; i--){
            for(int j = 0; j < i; j++){
                if(arr[i] < arr[j]){
                    int temp = arr[j];
                    arr[j] = arr[i];
                    arr[i] = temp;
                }
            }
        }
    }
}
