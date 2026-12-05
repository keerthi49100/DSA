package queue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

public class ReverseQueue {

    public void iterativeReverse(Queue<Integer> q){
        Deque<Integer> stack = new ArrayDeque<>();
        while(!q.isEmpty()){
            stack.push(q.poll());
        }
        while(!stack.isEmpty()){
            q.offer(stack.pop());
        }
    }

    public void recursiveReverse(Queue<Integer> q){
        if(q.isEmpty()){return;}
        int data = q.poll();
        recursiveReverse(q);
        q.offer(data);
    }
}
