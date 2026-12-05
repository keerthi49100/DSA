package queue;

import java.util.LinkedList;
import java.util.Queue;

public class StackUsingQueuePushCostly {
    Queue<Integer> q1,q2;
    public StackUsingQueuePushCostly(){
        q1 = new LinkedList<>();
        q2 = new LinkedList<>();
    }
    int top(){
        if(q1.isEmpty()){throw new RuntimeException("Stack is empty");}
        return q1.peek();
    }
    int size(){
        return q1.size();
    }
    int pop(){
        if(q1.isEmpty()){throw new RuntimeException("Stack is empty");}
        return q1.poll();
    }
    void push(int val){
        while(!q1.isEmpty()){
            q2.offer(q1.poll());
        }
        q1.offer(val);
        while(!q2.isEmpty()){
            q1.offer(q2.poll());
        }
    }
}
