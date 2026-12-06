package greedy;

import java.util.Arrays;

public class FractionalKnapsack {
    public static void main(String[] args) {
        Item[] arr = {new Item(10,60),new Item(40,40),new Item(20,100),new Item(30,120)};
        System.out.println(fractionalKnapsack(arr,50));
    }
    public static double fractionalKnapsack(Item[] arr, int w){
        Arrays.sort(arr);
        double result = 0;
        int i = 0;
        while(w > 0){
            if(arr[i].wt <= w){
                result += arr[i].val;
                w -= arr[i].wt;
            }else{
                result += arr[i].val*(w/arr[i].wt);
                return result;
            }
        }
        return result;
    }
}
class Item implements Comparable<Item>{
    int wt, val;
    public Item(int wt, int val){
        this.wt = wt;
        this.val = val;
    }

    @Override
    public int compareTo(Item i) {
        return Integer.compare(this.wt*i.val,i.wt*this.val);
    }
}