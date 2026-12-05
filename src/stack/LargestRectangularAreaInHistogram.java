package stack;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class LargestRectangularAreaInHistogram {
    public static void main(String[] args) {
        int[] arr = {6,2,5,4,1,5,6};
        System.out.println(getMaxAreaNaive(arr));
        System.out.println(getMaxArea(arr));
    }
    static int getMaxAreaNaive(int[] arr){
        int area = 0;
        for(int i = 0; i < arr.length; i++){
            int currArea = arr[i];
            for(int j = i-1; j >= 0; j--){
                if(arr[j] >= arr[i]){
                    currArea += arr[i];
                }else{break;}
            }
            for(int j = i+1; j < arr.length; j++){
                if(arr[j] >= arr[i]){
                    currArea += arr[i];
                }else{break;}
            }
            area = Math.max(area,currArea);
        }
        return area;
    }
    public static int getMaxArea(int[] arr){
        int[] ps = previousSmallerIndex(arr);
        int[] ns = nextSmallestIndex(arr);
        int area = 0;
        for(int i = 0; i < arr.length; i++){
            int currArea = arr[i];
            currArea += (ns[i] - i-1) * arr[i];
            currArea += (i - ps[i]-1) * arr[i];
            area = Math.max(area,currArea);
        }
        return area;
    }
    public static int[] previousSmallerIndex(int[] arr){
        int n = arr.length;
        int[] ps = new int[n];
        ps[0] = -1;
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(0);
        for(int i = 1; i < n; i++){
            while(!stack.isEmpty() && arr[stack.peek()] >= arr[i]){
                stack.pop();
            }
            ps[i] = stack.isEmpty()? -1:stack.peek();
            stack.push(i);
        }
        return ps;
    }

    public static int[] nextSmallestIndex(int arr[]){
        int n = arr.length;
        int[] ns = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();
        ns[n-1] = arr.length;
        stack.push(n-1);
        for(int i = n-2; i >= 0; i--){
            while(!stack.isEmpty() && arr[stack.peek()] >= arr[i]){
                stack.pop();
            }
            ns[i] = stack.isEmpty()? arr.length:stack.peek();
            stack.push(i);
        }
        return ns;
    }
}
