package stack;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class StockSpanProblem {
    public static void main(String[] args) {
        int[] arr = {60,10,20,40,35,30,50,70,65};
        System.out.println(Arrays.toString(stockSpanNaive(arr)));
        System.out.println(Arrays.toString(stockSpan(arr)));
    }
    static int[] stockSpan(int[] arr){
        int[] result = new int[arr.length];
        Deque<Integer> stack = new ArrayDeque<>();
        result[0] = 1;
        stack.push(0);
        for(int i = 1; i < arr.length; i++){
            while(!stack.isEmpty() && arr[stack.peek()] <= arr[i]){
                stack.pop();
            }
            result[i] = stack.isEmpty()?i+1:i-stack.peek();
            stack.push(i);
        }
        return result;
    }
    static int[] stockSpanNaive(int[] arr){
        int[] res = new int[arr.length];
        res[0] = 1;
        int i = 1;
        while(i < arr.length){
            int j = i, count = 1;
            while(j > 0 && arr[i] >= arr[j-1]){
                count++;
                j--;
            }
            res[i] = count;
            i++;
        }
        return res;
    }
}
