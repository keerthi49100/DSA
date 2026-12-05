package heap;

import java.util.Collections;
import java.util.PriorityQueue;

public class MedianOfStream {
    static PriorityQueue<Integer> maxHeap, minHeap;
    public static void main(String[] args) {
        int[] arr = {25,7,10,15,20};
        maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        minHeap = new PriorityQueue<>();
        medianOfStream(arr);
    }
    public static void medianOfStream(int[] arr){
        for(int i = 0; i < arr.length; i++){
            maxHeap.offer(arr[i]);
            minHeap.offer(maxHeap.poll());
            if(maxHeap.size() < minHeap.size()){
                maxHeap.offer(minHeap.poll());
            }
            System.out.print(getMedian()+" ");
        }
        System.out.println();
    }
    public static double getMedian(){
        if(maxHeap.size() == minHeap.size()){
            return (maxHeap.peek()+minHeap.peek())/2.0;
        }else{
            return (double)maxHeap.peek();
        }
    }
}
