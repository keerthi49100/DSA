package stack;

public class TwoStacks {
    int[] arr;
    int cap, top1, top2;
    public TwoStacks(int cap){
        this.arr = new int[cap];
        this.cap = cap;
        this.top1 = -1;
        this.top2 = cap;
    }
    public boolean push1(int val){
        if(this.top1 == this.top2-1){return false;}
        this.top1++;
        this.arr[this.top1] = val;
       return true;
    }
    public boolean push2(int val){
        if(this.top1 == this.top2-1){return false;}
        this.top2--;
        this.arr[this.top2] = val;
        return true;
    }
    public int pop1(){
        if(this.top1 == -1){throw new RuntimeException("Stack1 is Empty");}
        int res = this.arr[this.top1];
        this.top1--;
        return res;
    }
    public int pop2(){
        if(this.top2 == arr.length){throw new RuntimeException("Stack2 is Empty");}
        int res = this.arr[this.top2];
        this.top2++;
        return res;
    }
    public int size1(){
        return this.top1+1;
    }
    public int size2(){
        return this.arr.length-this.top2;
    }
    public boolean isEmpty1(){
        return this.top1 == -1;
    }
    public boolean isEmpty2(){
        return this.top2 == this.arr.length;
    }
}
