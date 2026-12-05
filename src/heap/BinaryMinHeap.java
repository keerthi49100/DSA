package heap;

public class BinaryMinHeap {
    int[] arr;
    int size, capacity;
    public BinaryMinHeap(int capacity){
        arr = new int[capacity];
        size = 0;
        this.capacity = capacity;
    }
    public int left(int i){return 2*i+1;}
    public int right(int i){return 2*i+2;}
    public int parent(int i){return (i-1)/2;}
    public boolean isFull(){return size == capacity;}
    public boolean isEmpty(){return size == 0;}
    /*public void insert(int val){
        if(isFull()){throw new RuntimeException("Binary Min Heap is full");}
        size++;
        arr[size-1] = val;
        int index = size-1, parent = parent(index);
        while(arr[parent] > arr[index]){
            int temp = arr[parent];
            arr[parent] = arr[index];
            arr[index] = temp;
            index = parent;
            if(index == 0){break;}
            parent = parent(index);
        }
    }*/
    public void insert(int val){
        if(isFull()){throw new RuntimeException("Binary Min Heap is full");}
        size++;
        arr[size-1] = val;
        for(int i = size-1; i != 0 && arr[parent(i)] > arr[i];){
            swap(arr,parent(i),i);
            i = parent(i);
        }
    }
    public void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    /*public void minHeapify(int i){
        if(i >= size){return;}
        int left = left(i);
        int right = right(i);
        if((left < size && arr[i] > arr[left]) || (right < size && arr[i] > arr[right])) {
            if (left < size && arr[left] < arr[i]) {
                swap(arr, left, i);
                minHeapify(left);
            } else if(right < size && arr[left] > arr[i]){
                swap(arr,right,i);
                minHeapify(right);
            }
        }
    }*/
    public void minHeapify(int i){
        if(i >= size){return;}
        int left = left(i);
        int right = right(i);
        int smallest = i;
        if(left < size && arr[left] < arr[i]){
            smallest = left;
        }
        if(right < size && arr[right] < arr[smallest]){
            smallest = right;
        }
        if(i != smallest){
            swap(arr,i,smallest);
            minHeapify(smallest);
        }
    }
    public void iterativeMinHeapify(int i){
        if(i >= size){return;}
        while(true){
            int left = left(i);
            int right = right(i);
            int smallest = i;
            if(left < size && arr[left] < arr[i]){
                smallest = left;
            }
            if(right < size && arr[right] < arr[smallest]){
                smallest = right;
            }
            if(i != smallest){
                swap(arr,i,smallest);
                i = smallest;
            }else{break;}
        }
    }
    public int getMin(){if(isEmpty()){throw new RuntimeException("Binary Min Heap is empty");}return arr[0];}
    public int extractMin(){
        if(isEmpty()){throw new RuntimeException("Binary Min Heap is empty");}
        if(size == 1){
            size--;
            return arr[0];
        }
        int result = arr[0];
        swap(arr,0,size-1);
        size--;
        minHeapify(0);
        return result;
    }
    public void decreaseKey(int index, int val){
        arr[index] = val;
        while(index != 0 && arr[parent(index)] > arr[index]){
            swap(arr,index,parent(index));
            index = parent(index);
        }
    }

    public void delete(int index){
        decreaseKey(index,Integer.MIN_VALUE);
        extractMin();
    }
    public void buildHeap(){
        for(int i = parent(size-1); i>= 0; i--){
            minHeapify(i);
        }
    }
}
