package recursion;

public class SortedArray {
    public static void main(String[] args){
        int arr[] = {23,49,92,98};
        System.out.println(sortedArray(arr, arr.length-1));
    }
    public static boolean sortedArray(int arr[], int n){
        if(n == 0){return true;}
        if(arr[n] < arr[n-1]){return false;}
        return sortedArray(arr,n-1);
    }
}
