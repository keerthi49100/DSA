package deque;

import java.util.ArrayDeque;
import java.util.Deque;

public class MaxinSubArraysOfSizeK {
    public static void main(String[] args) {
        int[] arr = {10,8,5,12,15,7,6};
        maxNaive(arr,3);
        max(arr,3);
    }
    static void maxNaive(int[] arr, int k){
        for(int i = 0; i < arr.length-k+1; i++){
            int result = arr[i];
            for(int j = i+1; j < i+k; j++){
                result = Math.max(result,arr[j]);
            }
            System.out.print(result+" ");
        }
        System.out.println();
    }
    static void max(int[] arr, int k){
        Deque<Integer> deque = new ArrayDeque<>();
        for(int i = 0; i < k; i++){
            if(i == 0){
                deque.addLast(i);
            }else{
                while(!deque.isEmpty() && arr[deque.peekLast()] <= arr[i]){
                    deque.removeLast();
                }
                deque.addLast(i);
            }
        }
        System.out.print(arr[deque.peekFirst()]+" ");
        for(int i = k; i < arr.length; i++){
            while(!deque.isEmpty() && deque.peekFirst() <= i-k){
                deque.removeFirst();
            }
            while(!deque.isEmpty() && arr[deque.peekLast()] <= arr[i]){
                deque.removeLast();
            }
            deque.addLast(i);
            System.out.print(arr[deque.peekFirst()]+" ");
        }
        System.out.println();
    }
}
