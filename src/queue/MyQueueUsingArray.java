package queue;

public class MyQueueUsingArray {
    int[] queue;
    int capacity, size;
    int front, rear;
    public MyQueueUsingArray(int capacity){
        this.capacity= capacity;
        this.size = 0;
        this.front = -1;
        this.rear= -1;
        queue = new int[capacity];
    }
    public boolean offer(int val){
        if(front == -1 && rear == -1){
            front = 0;
            rear = 0;
            queue[rear] = val;
            size++;
            return true;
        }else{
            if(isFull()){
                throw new RuntimeException("Queue is Full");
            }else{
                if(front < rear){
                    if(rear == queue.length-1){
                        if(front > 0){
                            this.rear = 0;
                            queue[rear] = val;
                            this.size++;
                            return true;
                        }else{
                            return false;
                        }
                    }else{
                        this.rear++;
                        queue[rear] = val;
                        this.size++;
                        return true;
                    }
                }else{
                    this.rear++;
                    queue[rear] = val;
                    this.size++;
                    return true;
                }
            }
        }
    }
    public int poll(){
        if(isEmpty()){throw new RuntimeException("Queue is empty");}
            if (front == queue.length - 1) {
                this.front = 0;
                this.size--;
                return queue[queue.length - 1];
            } else {
                this.front++;
                this.size--;
                return queue[front - 1];
            }
    }
    public int getFront(){
        if(isEmpty()){throw new RuntimeException("Queue is empty");}
        return queue[front];
    }
    public int getLast(){
        if(isEmpty()){throw new RuntimeException("Queue is empty");}
        return queue[rear];
    }
    public int size(){
        return this.size;
    }
    public boolean isFull(){
        return size == capacity;
    }
    public boolean isEmpty(){
        return size == 0;
    }
    public void print(){
        if(front < rear){
            for(int i = front; i <= rear; i++){
                System.out.print(queue[i]+" ");
            }
        }else{
            for(int i = front; i < queue.length; i++){
                System.out.print(queue[i]+" ");
            }
            for(int i = 0; i <= rear; i++){
                System.out.print(queue[i]+" ");
            }
        }
        System.out.println();
    }
    public static void main(String[] args) {
        MyQueueUsingArray myQueue = new MyQueueUsingArray(10);
        myQueue.offer(49);
        myQueue.offer(23);
        myQueue.offer(92);
        myQueue.offer(98);
        myQueue.print();
        myQueue.poll();
        myQueue.print();
        myQueue.offer(49);
        myQueue.print();
        myQueue.poll();
        myQueue.print();
        myQueue.poll();
        myQueue.print();
        myQueue.offer(49);
        myQueue.print();
        myQueue.offer(23);
        myQueue.print();
        myQueue.offer(92);
        myQueue.print();
        myQueue.offer(98);
        myQueue.print();
        myQueue.offer(49);
        myQueue.print();
        myQueue.offer(23);
        myQueue.print();
        myQueue.offer(92);
        myQueue.print();
        myQueue.offer(98);
        myQueue.print();
        myQueue.offer(49);
        myQueue.print();
        myQueue.offer(23);
        myQueue.print();
        myQueue.offer(92);
        myQueue.print();
        myQueue.offer(98);
        myQueue.print();
    }
}
