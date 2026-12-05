package stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class MyStackWithGetMinPositiveValues {
    Deque<Integer> stack;
    int min = Integer.MAX_VALUE;
    public MyStackWithGetMinPositiveValues(){
        stack = new ArrayDeque<>();
    }

    public static void main(String[] args) {
        MyStackWithGetMinPositiveValues myStack = new MyStackWithGetMinPositiveValues();
        myStack.push(5);myStack.push(10);myStack.push(20);myStack.push(2);myStack.push(6);myStack.push(4);
        System.out.println(myStack.pop());
        System.out.println(myStack.getMin());
        System.out.println(myStack.pop());
        System.out.println(myStack.getMin());
        myStack.push(2);
        System.out.println(myStack.pop());
        System.out.println(myStack.getMin());
        myStack.push(1);
        System.out.println(myStack.pop());
        System.out.println(myStack.getMin());
        System.out.println(myStack.pop());
        System.out.println(myStack.getMin());
    }

    void push(int val){
        if(stack.isEmpty()){
            stack.push(val);
            min = val;
        }else if(val <= min){
            stack.push(val-min);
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
        return (top <= 0)? min:top;
    }

    int pop(){
        int top = stack.pop();
        if(top <= 0){
            int res = min;
            min = min - top;
            return res;
        }else{
            return top;
        }
    }
}
