package recursion;

import java.util.Arrays;

public class MergeSort {
    public static void main(String[] args) {
        int arr[] = {23,98,92,49};
        System.out.println(Arrays.toString(mergeSort(arr)));
        mergeSort(arr,0,arr.length);
        System.out.println(Arrays.toString(arr));
    }
    static void mergeSort(int arr[], int start,  int end){
        if(end - start == 1){return;}
            int mid = start + (end-start)/2;
            mergeSort(arr,start,mid);
            mergeSort(arr,mid,end);
            merge(arr,start,mid,end);
    }
    static void merge(int arr[], int start, int mid, int end){
        int res[] = new int[end-start];
        int i = start, j = mid, k = 0;
        while (i < mid && j < end){
            if(arr[i] < arr[j]) {
                res[k] = arr[i];
                i++;
            }else{
                res[k] = arr[j];
                j++;
            }
            k++;
        }
        while(i < mid){
            res[k] = arr[i];
            i++;
            k++;
        }
        while(j < end){
            res[k] = arr[j];
            j++;k++;
        }
        for(int l = 0; l < res.length; l++){
            arr[start+l] = res[l];
        }
    }
    static int[] mergeSort(int arr[]){
        if(arr.length == 1){
            return arr;
        }
            int mid = arr.length/2;
            int left[] = mergeSort(Arrays.copyOfRange(arr,0,mid));
            int right[] = mergeSort(Arrays.copyOfRange(arr,mid,arr.length));
            return merge(left,right);
    }
    static int[] merge(int left[], int right[]){
        int res[] = new int[left.length+ right.length];
        int i = 0, j = 0, k = 0;
        while(i < res.length && j < left.length && k < right.length){
            if(left[j] < right[k]){
                res[i] = left[j];
                j++;
            }else{
                res[i] = right[k];
                k++;
            }
            i++;
        }
        while(j < left.length){
            res[i] = left[j];
            j++;
            i++;
        }
        while(k < right.length){
            res[i] = right[k];
            k++;
            i++;
        }
        return res;
    }
}
