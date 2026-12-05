package deque;

public class DequeUsingCircularArray {
    int[] arr;
    int front, size, capacity;
    public DequeUsingCircularArray(int capacity){
        arr = new int[capacity];
        size = 0;
        front = 0;
        this.capacity = capacity;
    }
    public boolean isFull(){
        return size == capacity;
    }
    public boolean isEmpty(){
        return size == 0;
    }
    public void insertFront(int val){
        if(isFull()){throw new RuntimeException("Deque is full");}
        front = (front-1+capacity)%capacity;
        arr[front] = val;
        size++;
    }
    public void removeFirst(){
        if(isEmpty()){throw new RuntimeException("Deque is empty");}
        front = (front+1)%capacity;
        size--;
    }
    public void insertRear(int val){
        if(isFull()){throw new RuntimeException("Deque is full");}
        int rear = (front+size-1)%capacity;
        rear = (rear+1)%capacity;
        arr[rear] = val;
        size++;
    }
    public void removeRear(){
        if(isEmpty()){throw new RuntimeException("Deque is empty");}
        size--;
    }
    public int getRear(){
        if(isEmpty()){throw new RuntimeException("Deque is empty");}
        return (front+size-1)%capacity;
    }
    public int getFront(){
        if(isEmpty()){throw new RuntimeException("Deque is empty");}
        return front;
    }
}
