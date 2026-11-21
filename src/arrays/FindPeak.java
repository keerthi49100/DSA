package arrays;

public class FindPeak {
    public static void main(String[] args) {
        int[] arr = {12,13,14,15,7,6};
        System.out.println(peakNaive(arr));
        System.out.println(peakUsingBS(arr));
    }
    static int peakNaive(int[] arr){
        if(arr.length == 0){return 0;}
        if(arr[0] >= arr[1]){return 0;}
        int n = arr.length;
        if(arr[n-1] >= arr[n-2]){return n-1;}
        for(int i = 1; i < n-1; i++){
            if(arr[i] >= arr[i-1] && arr[i] >= arr[i+1]){
                return i;
            }
        }
        return -1;
    }
    static int peakUsingBS(int[] arr){
        if(arr.length == 0){return 0;}
        if(arr[0] >= arr[1]){return 0;}
        int n = arr.length;
        if(arr[n-1] >= arr[n-2]){return n-1;}
        int start = 0, end = n-1, mid = -1;
        while(start <= end){
            mid = start + (end-start)/2;
            if((mid == 0 || arr[mid-1] <= arr[mid]) && (mid == n-1 || arr[mid+1] <= arr[mid])){return mid;}
            else if(mid > 0 && arr[mid-1] >= arr[mid]){
                end = mid-1;
            }else{
                start = mid+1;
            }
        }
        return -1;
    }
}
