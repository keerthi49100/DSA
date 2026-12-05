package stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class QueueUsingSingleStack {
    Deque<Integer> stack;
    public QueueUsingSingleStack(){
        stack = new ArrayDeque<>();
    }
    public void offer(int val){
        stack.push(val);
    }
    public int poll(){
        if(stack.isEmpty()){throw new RuntimeException("Queue is empty");}
        int x = stack.pop();
        if(stack.isEmpty()){return x;}
        int item = poll();
        stack.push(x);
        return item;
    }
    public int front(){
        if(stack.isEmpty()){throw new RuntimeException("Queue is empty");}
        int x = stack.pop();
        if(stack.isEmpty()){stack.push(x);return x;}
        int item = front();
        stack.push(x);
        return item;
    }
}
