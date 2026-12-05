package deque;

import java.util.ArrayDeque;
import java.util.Deque;

public class DataStructureMinMax {
    Deque<Integer> deque;
    public DataStructureMinMax(){
        deque = new ArrayDeque<>();
    }
    public void insertMin(int val){
        deque.offerFirst(val);
    }
    public void insertMax(int val){
        deque.offerLast(val);
    }
    int getMin(){
        if(isEmpty()){throw new RuntimeException("Data Structure is empty");}
        return deque.peekFirst();
    }
    int getMax(){
        if(isEmpty()){throw new RuntimeException("Data Structure is empty");}
        return deque.peekLast();
    }
    int extractMin(){
        if(isEmpty()){throw new RuntimeException("Data Structure is empty");}
        return deque.pollFirst();
    }
    int extractMax(){
        if(isEmpty()){throw new RuntimeException("Data Structure is empty");}
        return deque.pollLast();
    }
    boolean isEmpty(){
       return deque.isEmpty();
    }
}
