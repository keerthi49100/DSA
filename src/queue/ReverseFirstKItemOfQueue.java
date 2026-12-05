package queue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

public class ReverseFirstKItemOfQueue {
    void reverseK(Queue<Integer> q, int k){
        Deque<Integer> stack = new ArrayDeque<>();
        for(int i =0; i < k; i++){
            stack.push(q.poll());
        }
        while(!stack.isEmpty()){
            q.offer(stack.poll());
        }
        for(int i = k; i < q.size(); i++){
            q.offer(q.poll());
        }
    }
}
