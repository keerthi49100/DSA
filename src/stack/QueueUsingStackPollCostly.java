package stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class QueueUsingStackPollCostly {
    Deque<Integer> stack1, stack2;
    public QueueUsingStackPollCostly(){
        stack1 = new ArrayDeque<>();
        stack2 = new ArrayDeque<>();
    }
    void offer(int val){
        stack1.push(val);
    }
    int poll(){
        if(stack1.isEmpty()){throw new RuntimeException("Queue is empty");}
        while(stack1.size() != 1){
            stack2.push(stack1.pop());
        }
        int result = stack1.pop();
        while(!stack2.isEmpty()){
            stack1.push(stack2.pop());
        }
        return result;
    }
    int peek(){
        while(stack1.size() != 1){
            stack2.push(stack1.pop());
        }
        int result = stack1.peek();
        stack2.push(result);
        while(!stack2.isEmpty()){
            stack1.push(stack2.pop());
        }
        return result;
    }
}
