package recursion;

public class BinarySearch {
    public static void main(String[] args){
        int arr[] = {23,49,92,98};
        System.out.println(binarySearch(arr, 98,0,arr.length-1));
    }
    public static int binarySearch(int arr[], int x, int start, int end){
        if(start > end){return -1;}
        int mid = start + (end-start)/2;
        if(arr[mid] == x){
            return mid;
        }else if(arr[mid] > x){
            return binarySearch(arr,x,start,mid-1);
        }
        return binarySearch(arr,x, mid+1,end);
    }
}
