package stack;

import java.util.Arrays;

public class MyStack {
    int arr[];
    int cap;
    int top;
    public MyStack(int cap){
        this.arr = new int[cap];
        this.cap = cap;
        this.top = -1;
    }
    public void push(int val){
        if(top == cap-1){throw new RuntimeException("Stack Overflow");}
        this.top++;
        arr[top] = val;
    }
    public int pop(){
        if(top == -1){
            throw new RuntimeException("Stack Underflow");
        }
        int res = arr[top];
        this.top--;
        return res;
    }
    public int peek(){
        if(top == -1){
            throw new RuntimeException("Stack Underflow");
        }
        int res = arr[top];
        return res;
    }
    public boolean isEmpty(){
        return top == -1;
    }
    public int size(){
        return top+1;
    }

    public static void main(String[] args) {
        MyStack stack = new MyStack(11);
        stack.push(49);stack.push(23);stack.push(92);stack.push(98);
        System.out.println(stack.peek());
        System.out.println(stack.pop());
        System.out.println(stack.isEmpty());
        System.out.println(stack.size());
    }
}
