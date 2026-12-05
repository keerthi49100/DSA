package deque;

public class DequeUsingArraySimpleImplementation {
    int[] arr;
    int  size, capacity;
    public DequeUsingArraySimpleImplementation(int capacity){
        arr = new int[capacity];
        size = 0;
        this.capacity = capacity;
    }
    public int size(){
        return size;
    }
    public boolean isEmpty(){
        return size == 0;
    }
    public boolean isFull(){
        return size == capacity;
    }
    public void insertAtFront(int val){
        if(isFull()){throw new RuntimeException("Deque is full");}
        for(int i = size-1; i >= 0; i--){
            arr[i+1] = arr[i];
        }
        arr[0] = val;
        size++;
    }
    public void removeFront(){
        if(isEmpty()){throw new RuntimeException("Deque is empty");}
        for(int i = 1; i < size; i++){
            arr[i-1] = arr[i];
        }
        size--;
    }
    public void insertLast(int val){
        if(isFull()){throw new RuntimeException("Deque is full");}
        arr[size] = val;
        size++;
    }
    public void removeLast(){
        if(isEmpty()){throw new RuntimeException("Deque is empty");}
        size--;
    }
    public int getFront(){
        if(isEmpty()){throw new RuntimeException("Deque is empty");}
        return arr[0];
    }
    public int getLast(){
        if(isEmpty()){throw new RuntimeException("Deque is empty");}
        return arr[size-1];
    }
}
