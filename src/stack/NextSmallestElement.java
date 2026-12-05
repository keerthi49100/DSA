package stack;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class NextSmallestElement {
    public static void main(String[] args) {
        int arr[] = {49,23,98,92};
        System.out.println(Arrays.toString(nextSmallestNaive(arr)));
        System.out.println(Arrays.toString(nextSmallest(arr)));
    }
    public static int[] nextSmallestNaive(int[] arr){
        int[] ns = new int[arr.length];
        ns[arr.length-1] = Integer.MAX_VALUE;
        for(int i = arr.length-2; i >= 0; i--){
            int j = i + 1;
            while(j < arr.length && arr[j] >= arr[i]){
                j++;
            }
            if(j == arr.length){
                ns[i] = Integer.MAX_VALUE;
            }else {
                ns[i] = arr[j];
            }
        }
        return ns;
    }
    public static int[] nextSmallest(int arr[]){
        int n = arr.length;
        int[] ns = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();
        ns[n-1] = Integer.MAX_VALUE;
        stack.push(arr[n-1]);
        for(int i = n-2; i >= 0; i--){
            while(!stack.isEmpty() && stack.peek() >= arr[i]){
                stack.pop();
            }
            ns[i] = stack.isEmpty()?Integer.MAX_VALUE:stack.peek();
            stack.push(arr[i]);
        }
        return ns;
    }
}
