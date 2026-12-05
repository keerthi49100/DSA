package stack;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class NextGreaterElement {
    public static void main(String[] args) {
        int[] arr = {5,15,10,8,6,12,9,18};
        System.out.println(Arrays.toString(nextGreaterElementNaive(arr)));
        System.out.println(Arrays.toString(nextGreater(arr)));
    }
    static int[] nextGreaterElementNaive(int[] arr){
        int[] res = new int[arr.length];
        res[arr.length-1] = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length-1; i++){
            int j = i+1;
            while(j < arr.length && arr[i] >= arr[j]){
                j++;
            }
            if(j == arr.length){
                res[i] = Integer.MIN_VALUE;
            }else{
                res[i] = arr[j];
            }
        }
        return res;
    }
    static int[] nextGreater(int[] arr){
        Deque<Integer> stack = new ArrayDeque<>();
        int n = arr.length;
        int[] res = new int[n];
        res[n-1] = Integer.MIN_VALUE;
        stack.push(arr[n-1]);
        for(int i = n-2; i >= 0; i--){
            while(!stack.isEmpty() && stack.peek() <= arr[i]){
                stack.pop();
            }
            res[i] = stack.isEmpty()?Integer.MIN_VALUE:stack.peek();
            stack.push(arr[i]);
        }
        return res;
    }
}
