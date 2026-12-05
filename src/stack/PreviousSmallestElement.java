package stack;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class PreviousSmallestElement {
    public static void main(String[] args) {
        int[] arr = {23,49,92,98};
        System.out.println(Arrays.toString(previousSmallerNaive(arr)));
        System.out.println(Arrays.toString(previousSmaller(arr)));
    }
    public static int[] previousSmallerNaive(int[] arr){
        int n = arr.length;
        int[] ps = new int[n];
        ps[0] = Integer.MAX_VALUE;
        for(int i = 1; i < n; i++){
            int j = i-1;
            while(j >= 0 && arr[j] >= arr[i]){
                j--;
            }
            if(j == n){
                ps[i] = Integer.MAX_VALUE;
            }else{
                ps[i] = arr[j];
            }
        }
        return ps;
    }
    public static int[] previousSmaller(int[] arr){
        int n = arr.length;
        int[] ps = new int[n];
        ps[0] = Integer.MAX_VALUE;
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(arr[0]);
        for(int i = 1; i < n; i++){
            while(!stack.isEmpty() && stack.peek() >= arr[i]){
                stack.pop();
            }
            ps[i] = stack.isEmpty()?Integer.MAX_VALUE:stack.peek();
            stack.push(arr[i]);
        }
        return ps;
    }
}
