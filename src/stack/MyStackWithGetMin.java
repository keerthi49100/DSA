package stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class MyStackWithGetMin {
    Deque<Integer> stack;
    int min = Integer.MAX_VALUE;
    public MyStackWithGetMin(){
        stack = new ArrayDeque<>();
    }

    public static void main(String[] args) {
        MyStackWithGetMin mystack = new MyStackWithGetMin();
    }

    void push(int val){
        if(stack.isEmpty()){
            stack.push(val);
            min = val;
        }else if(val <= min){
            stack.push(2*val-min);
            min = val;
        }else{
            stack.push(val);
        }
    }
    int getMin(){
        return min;
    }
    int peek(){
        int top = stack.peek();
        if(top <= min){
            return min;
        }else{
            return top;
        }
    }
    int pop(){
        int top = stack.pop();
        if(top <= min){
            int res = min;
            min = 2*min-top;
            return res;
        }else{
            return top;
        }
    }
}
