package stack;

import java.util.ArrayList;
import java.util.List;

public class MyStack2 {
    List<Integer> stack;
    public MyStack2(){
        stack = new ArrayList<>();
    }
    public void push(int val){
        stack.add(val);
    }
    public int pop(){
        if(stack.isEmpty()){throw new RuntimeException("Stack is Empty");}
        int res = stack.getLast();
        stack.removeLast();
        return res;
    }
    public int peek(){
        if(stack.isEmpty()){throw new RuntimeException("Stack is Empty");}
        return stack.getLast();
    }
    public boolean isEmpty(){
        return stack.isEmpty();
    }
    public int size(){
        return stack.size();
    }
}
