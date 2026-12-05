package queue;

public class MyQueueUsingCircularArray {
    int[] queue;
    int capacity, size;
    int front;
    public MyQueueUsingCircularArray(int capacity){
        this.capacity= capacity;
        this.size = 0;
        this.front = -1;
        queue = new int[capacity];
    }
    public boolean isFull(){
        return capacity == size;
    }
    public boolean isEmpty(){
        return size == 0;
    }
    public int getFrontIndex(){
        if(isEmpty()){throw new RuntimeException("Queue is empty");}
        return front;
    }
    public int getRearIndex(){
        if(isEmpty()){throw new RuntimeException("Queue is empty");}
        return (front+size-1)%capacity;
    }
    public void offer(int val){
        if(isFull()){
            throw new RuntimeException("Queue is full");
        }
        int rear = getRearIndex();
        rear = (rear+1)%capacity;
        queue[rear] = val;
        size++;
    }
    public int poll(){
        if(isEmpty()){throw new RuntimeException("Queue is empty");}
        int value = queue[front];
        front = (front+1)%capacity;
        size--;
        return value;
    }
}
