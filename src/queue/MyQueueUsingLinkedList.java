package queue;

public class MyQueueUsingLinkedList {
    Node front, rear;
    int size;
   public MyQueueUsingLinkedList(){
        this.front = null;
        this.rear = null;
        this.size = 0;
    }
    public boolean isEmpty(){
        return front == null;
    }
    public int size(){
       return size;
    }
    public void push(int val){
        if(isEmpty()){
            front = new Node(val);
            rear = front;
        }else{
            Node node = new Node(val);
            rear.next = node;
            rear = rear.next;
        }
        size++;
    }
    public int pop(){
       if(isEmpty()){throw new RuntimeException("Queue is empty");}
       int result = this.front.data;
       this.front = this.front.next;
       if(null == front){rear = null;}
       size--;
       return result;
    }
}
class Node{
    int data;
    Node next;
    public Node(int data){
        this.data = data;
    }
}