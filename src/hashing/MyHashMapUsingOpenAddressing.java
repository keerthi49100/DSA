package hashing;

import java.util.Arrays;

public class MyHashMapUsingOpenAddressing {
    public static void main(String[] args) {
        MyHashMapUsingOpenAddressing myHashMap = new MyHashMapUsingOpenAddressing(7);
        System.out.println(myHashMap.insert(49));
        System.out.println(myHashMap.search(23));
        System.out.println(myHashMap.insert(23));
        System.out.println(myHashMap.insert(92));
        System.out.println(myHashMap.insert(98));
        System.out.println(myHashMap.remove(98));
        System.out.println(myHashMap.search(98));
        System.out.println(myHashMap.insert(98));
        System.out.println(myHashMap.insert(149));
        System.out.println(myHashMap.insert(249));
        System.out.println(myHashMap.insert(349));
        System.out.println(myHashMap.insert(149));
        System.out.println(myHashMap.remove(149));
        System.out.println(myHashMap.search(149));
        System.out.println(myHashMap.insert(149));
    }
    int[] arr;
    int cap, size;
    public MyHashMapUsingOpenAddressing(int cap){
        this.cap = cap;
        this.size = 0;
        arr = new int[cap];
        Arrays.fill(arr,-1);
    }
    public int computeHash(int key){
        return key%cap;
    }
    public boolean search(int key){
        int hash = computeHash(key);
        for(int i = hash; i < cap; i++){
            if(arr[i] != -1 && arr[i] == key){
                return true;
            }else if(arr[i] == -1){
                return false;
            }
        }
        for(int i = 0; i < hash; i++){
            if(arr[i] != -1 && arr[i] == key){
                return true;
            }else if(arr[i] == -1){
                return false;
            }
        }
        return false;
    }

    public boolean insert(int key){
        if(size == cap){
            System.out.println("HashMap is full");
            return false;
        }
        int hash = computeHash(key);
        for(int i = hash; i < cap; i++){
            if(arr[i] == key){return false;}
            if(arr[i] == -1 || arr[i] == -2){
                arr[i] = key;
                this.size++;
                return true;
            }
        }
        for(int i = 0; i < hash; i++){
            if(arr[i] == key){return false;}
            if(arr[i] == -1 || arr[i] == -2){
                arr[i] = key;
                this.size++;
                return true;
            }
        }
        return false;
    }

    public boolean remove(int key){
        int hash = computeHash(key);
        for(int i = hash; i < cap; i++){
            if(arr[i] == key){
                arr[i] = -2;
                this.size--;
                return true;
            }else if(arr[i] == -1){
                return false;
            }
        }
        for(int i = 0; i < hash; i++){
            if(arr[i] == key){
                arr[i] = -2;
                this.size--;
                return true;
            }else if(arr[i] == -1){
                return false;
            }
        }
        return false;
    }
}
