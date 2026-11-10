package arrays;

import java.util.Arrays;

public class OperationsInArray {
    public static void main(String[] args) {
        int arr[] = {10,49,23,0,0,0,0};
        int size = insert(arr,1,11,2);
        System.out.println(Arrays.toString(arr));
        System.out.println(size);
        delete(arr,11,3);
        System.out.println(Arrays.toString(arr));
        System.out.println(search(arr,49));
        System.out.println(search(arr,98));
        System.out.println(largestIndex(arr));
        System.out.println(secondLargestIndex(arr));
        reverse(arr);
        System.out.println(Arrays.toString(arr));
        reverse(arr);
        int arr2[] = {10,10,10,20,20,30,40,50,50};
        System.out.println(Arrays.toString(arr2));
        System.out.println(removeDuplicates(arr2));
        System.out.println(Arrays.toString(arr2));
        int arr3[] = {10,10,10,20,20,30,40,50,50};
        System.out.println(Arrays.toString(arr3));
        System.out.println(removeDups(arr3));
        System.out.println(Arrays.toString(arr3));
        leftRotate(arr3);
        System.out.println(Arrays.toString(arr3));
        System.out.println(Arrays.toString(leftRotateByD(arr3,29)));
        System.out.println(Arrays.toString(arr3));
        leftRotateByD2(arr3,2);
        System.out.println(Arrays.toString(arr3));
    }
    static int insert(int arr[], int index, int value, int n){
        if(n == arr.length){return n;}
        for(int i = n; i >= index; i--){
            arr[i+1] = arr[i];
        }
        arr[index] = value;
        return n+1;
    }
    static int delete(int arr[], int remove, int n){
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == remove){
                if(i == n){return n;}
                for(int j = i; j < n; j++){
                    arr[j] = arr[j+1];
                }
                arr[n] = 0;
            }
        }
        return n-1;
    }
    static int search(int arr[], int target){
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == target){
                return i;
            }
        }
        return -1;
    }
    static int largestIndex(int arr[]){
        if(arr.length == 0){return -1;}
        int maxIndex = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] > arr[maxIndex]){
                maxIndex = i;
            }
        }
        return maxIndex;
    }
    static int secondLargestIndex(int arr[]){
        if(arr.length <= 1){return -1;}
        int maxIndex = 0, secondMax = -1;
        for(int i = 1; i < arr.length; i++){
            if(arr[i] > arr[maxIndex]){
                secondMax = maxIndex;
                maxIndex = i;
            }else{
                if(secondMax == -1){
                    secondMax = i;
                }else{
                    if(arr[i] > arr[secondMax]){
                        secondMax = i;
                    }
                }
            }
        }
        return secondMax;
    }
    static void reverse(int arr[]){
        if(arr.length == 0){return;}
        int start = 0, end = arr.length-1;
        while(start < end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;end--;
        }
    }
    static int removeDuplicates(int arr[]){
        int i = 0, j = 1;
        for(; j < arr.length; j++){
            while(j < arr.length && arr[j] == arr[j-1]){
                j++;
            }
            if(j < arr.length) {
                i++;
                arr[i] = arr[j];
            }
        }
        for(int index = i+1; index < arr.length; index++){
            arr[index] = 0;
        }
        return i+1;
    }
    static int removeDups(int arr[]){
        if(arr.length <= 1){return arr.length-1;}
        int res = 1;
        for(int i = 1; i < arr.length; i++){
            if(arr[i] != arr[res-1]){
                arr[res] = arr[i];
                res++;
            }
        }
        return res;
    }
    static void leftRotate(int arr[]){
        if(arr.length <= 1){return;}
        int first = arr[0];
        for(int i = 1; i < arr.length; i++){
            arr[i-1] = arr[i];
        }
        arr[arr.length-1] = first;
    }
    static int[] leftRotateByD(int arr[], int d){
        d = d% arr.length;
        int res[] = new int[arr.length];
        for(int i = 0; i < d; i++){
            res[arr.length-d+i] = arr[i];
        }
        for(int i = d, j = 0; i < arr.length; i++,j++){
            res[j] = arr[i];
        }
        return res;
    }
    static void leftRotateByD2(int arr[], int d){
        int temp[] = new int[d];
        for(int i = 0; i < d; i++){
            temp[i] = arr[i];
        }
        for(int i = d; i < arr.length; i++){
            arr[i-d] = arr[i];
        }
        for(int i = 0; i < d; i++){
            arr[arr.length-d+i] = temp[i];
        }
    }
}
