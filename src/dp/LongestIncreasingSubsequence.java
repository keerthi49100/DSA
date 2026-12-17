package dp;

import java.util.ArrayList;
import java.util.List;

public class LongestIncreasingSubsequence {
    public static void main(String[] args) {
        LongestIncreasingSubsequence obj = new LongestIncreasingSubsequence();
        int[] arr = {1,3,6,7,9,4,10,5,6};
        System.out.println(obj.lis1(arr));
        System.out.println(obj.lis(arr));
        System.out.println(obj.lisUsingList(arr));
    }

    public int lisUsingList(int[] arr){
        List<Integer> tail = new ArrayList<>(arr.length);
        tail.add(arr[0]);
        for(int i = 1; i < arr.length; i++){
            if(arr[i] > tail.get(tail.size()-1)){
                tail.add(arr[i]);
            }else{
                int ceilIndex = binarySearch(tail,0,tail.size()-1,arr[i]);
                tail.set(ceilIndex,arr[i]);
            }
        }
        return tail.size();
    }

    public int binarySearch(List<Integer> arr, int start, int end, int x){
        while(start < end){
            int mid = start + (end-start)/2;
            if(arr.get(mid) >= x){
                end = mid;
            }else{
                start = mid+1;
            }
        }
        return end;
    }

    public int lis(int[] arr){
        int[] tail = new int[arr.length];
        int len = 1;
        tail[0] = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i] > tail[len-1]){
                tail[len] = arr[i];
                len++;
            }else{
                int ceilIndex = binarySearch(tail,0,len-1,arr[i]);
                tail[ceilIndex] = arr[i];
            }
        }
        return len;
    }

    public int binarySearch(int[] arr, int start, int end, int x){
        while(start < end){
            int mid = start + (end-start)/2;
            if(arr[mid] >= x){
                end = mid;
            }else{
                start = mid+1;
            }
        }
        return end;
    }

    public int lis1(int[] arr){
        int n = arr.length;
        int[] lis = new int[n];
        lis[0] = 1;
        int result = 1;
        for(int i = 1; i < n; i++){
            lis[i] = 1;
            for(int j = 0; j < i; j++){
                if(arr[j] < arr[i]){
                    lis[i] = Math.max(lis[i],lis[j]+1);
                    result = Math.max(result,lis[i]);
                }
            }
        }
        return result;
    }

}
