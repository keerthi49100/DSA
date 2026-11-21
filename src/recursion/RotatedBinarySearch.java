package recursion;

public class RotatedBinarySearch {
    public static void main(String[] args) {
        int arr[] = {23,49,92,98,1,2,3,4};
        System.out.println(rotatedBinarySearch(arr, 1,0,arr.length-1));
    }
    public static int rotatedBinarySearch(int arr[], int key, int start, int end){
        if(start > end){return -1;}
        int mid = start + (end-start)/2;
        if(arr[mid] == key){return mid;}
        else if(arr[start] <= arr[mid]) {
            if (arr[start] <= key && key <= arr[mid]) {
                return rotatedBinarySearch(arr, key, start, mid - 1);
            }else{
                return rotatedBinarySearch(arr,key,mid+1,end);
            }
        }else{
            if(arr[mid] <= key && arr[end] >= key){
                return rotatedBinarySearch(arr,key,mid+1,end);
            }else{
                return rotatedBinarySearch(arr,key,start,mid-1);
            }
        }
    }
}
