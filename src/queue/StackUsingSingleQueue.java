package queue;

import java.util.LinkedList;
import java.util.Queue;

public class StackUsingSingleQueue {
    Queue<Integer> q;
    public StackUsingSingleQueue(){
        q = new LinkedList<>();
    }
    void push(int val){
        q.offer(val);
        int size = q.size();
        for(int i = 0; i < size-1; i++){
            q.offer(q.peek());
            q.poll();
        }
    }
    int pop(){
        if(q.isEmpty()){throw new RuntimeException("Stack is empty");}
        return q.poll();
    }
    int peek(){
        if(q.isEmpty()){throw new RuntimeException("Stack is empty");}
        return q.peek();
    }
}
