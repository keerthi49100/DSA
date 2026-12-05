package stack;

import linkedlists.LinkedList;

public class MyStack3 {
    LinkedListNode stack;
    int size;
    public MyStack3(){
        this.size = 0;
    }
    public void push(int data){
        LinkedListNode head = new LinkedListNode(data);
        head.next = stack;
        this.stack = head;
        this.size++;
    }
    public int pop(){
        if(this.stack == null){throw new RuntimeException("Stack is Empty");}
        int result = this.stack.data;
        this.stack = this.stack.next;
        this.size--;
        return result;
    }
    public int peek(){
        if(this.stack == null){throw new RuntimeException("Stack is Empty");}
        return this.stack.data;
    }
    public boolean isEmpty(){
        return stack == null;
    }
    public int size(){
        return this.size;
    }

    public static void main(String[] args) {
        MyStack3 stack = new MyStack3();
        stack.push(49);stack.push(23);
        System.out.println(stack.peek());
        System.out.println(stack.pop());
        System.out.println(stack.isEmpty());
        System.out.println(stack.size());
        System.out.println(stack.peek());
    }
}
class LinkedListNode{
    int data;
    LinkedListNode next;
    public LinkedListNode(int data){
        this.data = data;
    }
}
