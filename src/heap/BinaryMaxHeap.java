package heap;

import java.util.ArrayList;
import java.util.List;

public class BinaryMaxHeap {
    int size, capacity;
    List<Integer> arr;
    BinaryMaxHeap(int capacity){
        arr = new ArrayList<>(capacity);
        size = 0;
        this.capacity = capacity;
    }
    public int left(int i){return 2*i+1;}
    public int right(int i){return 2*i+2;}
    public int parent(int i){return (i-1)/2;}
    public boolean isEmpty(){return size == 0;}
    public void insert(int val){
        size++;
        if(arr.size() < size -1){
            arr.add(val);
        }else{
            arr.set(size-1,val);
        }
        for(int i = size-1; i != 0 && arr.get(parent(i)) < arr.get(i);){
            swap(arr,i,parent(i));
            i = parent(i);
        }
    }
    public void swap(List<Integer> arr,int i, int j){
        int temp = arr.get(i);
        arr.set(i,arr.get(j));
        arr.set(j,temp);
    }
    public void maxHeapify(int i, int n){
        int left = left(i);
        int right = right(i);
        int largest = i;
        if(left < n && arr.get(left) > arr.get(i)){
            largest = left;
        }
        if(right < n && arr.get(right) > arr.get(largest)){
            largest = right;
        }
        if( i != largest){
            swap(arr,i,largest);
            maxHeapify(largest,n);
        }
    }
    public int getMax(){
        if(isEmpty()){throw new RuntimeException("Binary Max Heap is empty");}
        return arr.getFirst();
    }
    public int extractMax(){
        if(isEmpty()){throw new RuntimeException("Binary Max Heap is empty");}
        if(size == 1){
            size--;
            return arr.getFirst();
        }
        int result = arr.getFirst();
        swap(arr,0,size-1);
        size--;
        maxHeapify(0,size);
        return result;
    }
    public void increaseKey(int index, int val){
        arr.set(index,val);
        while(index != 0 && arr.get(parent(index)) < arr.get(index)){
            swap(arr,index,parent(index));
            index = parent(index);
        }
    }
    public void delete(int index){
        increaseKey(index,Integer.MAX_VALUE);
        extractMax();
    }
    public void buildMaxHeap(){
        for(int i = parent(size-1); i >= 0; i--){
            maxHeapify(i,size);
        }
    }
    public void heapSort(){
        buildMaxHeap();
        for(int i = arr.size()-1; i>= 1; i--){
            swap(arr,0,i);
            maxHeapify(0,i);
        }
    }
}
