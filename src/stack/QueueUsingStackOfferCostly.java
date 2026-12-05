package stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class QueueUsingStackOfferCostly {
    Deque<Integer> stack1, stack2;
    public QueueUsingStackOfferCostly(){
        stack1 = new ArrayDeque<>();
        stack2 = new ArrayDeque<>();
    }
    void offer(int val){
        while(!stack1.isEmpty()){
            stack2.push(stack1.pop());
        }
        stack1.push(val);
        while(!stack2.isEmpty()){
            stack1.push(stack2.pop());
        }
    }
    int poll(){
        if(stack1.isEmpty()){throw new RuntimeException("Queue is empty");}
        return stack1.pop();
    }
    int front(){
        if(stack1.isEmpty()){throw new RuntimeException("Queue is eempty");}
        return stack1.peek();
    }
}
