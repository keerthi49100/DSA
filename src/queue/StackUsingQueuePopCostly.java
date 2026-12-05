package queue;

import java.util.LinkedList;
import java.util.Queue;

public class StackUsingQueuePopCostly {
    Queue<Integer> q1, q2;
    public StackUsingQueuePopCostly(){
        q1 = new LinkedList<>();
        q2 = new LinkedList<>();
    }
    void push(int value){
       q1.offer(value);
    }
    int pop(){
        while(q1.size() == 1){
            q2.offer(q1.poll());
        }
        int result = q1.poll();
        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;
        return result;
    }
}
