package stack;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class PreviousGreaterElement {
    public static void main(String[] args) {
        int[] arr = {15, 10, 18, 12, 4, 6, 2, 8};
        System.out.println(Arrays.toString(previousGreaterNaive(arr)));
        System.out.println(Arrays.toString(prevGreater(arr)));
    }
    static int[] previousGreaterNaive(int[] arr){
        int[] res = new int[arr.length];
        res[0] = Integer.MIN_VALUE;
        for(int i = 1; i < arr.length; i++){
            int j = i;
            while(j >= 0 && arr[i] >= arr[j]){
                j--;
            }
            if(j == -1){
                res[i] = Integer.MIN_VALUE;
            }else{
                res[i] = arr[j];
            }
        }
        return res;
    }
    static int[] prevGreater(int[] arr){
        int[] res = new int[arr.length];
        Deque<Integer> stack = new ArrayDeque<>();
        res[0] = Integer.MIN_VALUE;
        stack.push(arr[0]);
        for(int i = 1; i < arr.length; i++){
            while(!stack.isEmpty() && stack.peek() <= arr[i]){
                stack.pop();
            }
            res[i] = stack.isEmpty()?Integer.MIN_VALUE:stack.peek();
            stack.push(arr[i]);
        }
        return res;
    }
}
