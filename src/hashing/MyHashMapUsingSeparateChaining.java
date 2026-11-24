package hashing;

import java.util.ArrayList;
import java.util.LinkedList;

public class MyHashMapUsingSeparateChaining {
    public static void main(String[] args) {
        MyHashMapUsingSeparateChaining hashMap = new MyHashMapUsingSeparateChaining(10);
        hashMap.insert(1,49);
        hashMap.insert(2,23);
        hashMap.insert(3,92);
        hashMap.insert(4,98);
        System.out.println(hashMap.search(1));
        hashMap.remove(4);
        System.out.println(hashMap.get(4));
    }
    int bucketSize;
    ArrayList<LinkedList<MapNode>> hashtable;
    public MyHashMapUsingSeparateChaining(int b){
        bucketSize = b;
        hashtable = new ArrayList<>();
        for(int i = 0; i < bucketSize; i++){
            hashtable.add(new LinkedList<>());
        }
    }

    public void insert(int key, int value){
        int hash = computeHash(key);
        MapNode node = new MapNode(key,value);
        hashtable.get(hash).add(node);
    }

    public boolean search(int key){
        int hash = computeHash(key);
        LinkedList<MapNode> chain = hashtable.get(hash);
        for(MapNode node : chain){
            if(node.key == key){
                return true;
            }
        }
        return false;
    }

    public void remove(int key){
        int hash = computeHash(key);
        if(null == hashtable.get(hash)){
            return;
        }
        LinkedList<MapNode> chain = hashtable.get(hash);
        MapNode keyNode = null;
        for(MapNode node : chain){
            if(node.key == key){
                keyNode = node;
            }
        }
        if(null != keyNode){
            chain.remove(keyNode);
        }
    }
    public Integer get(int key){
        int hash = computeHash(key);
        LinkedList<MapNode> chain = hashtable.get(hash);
        for(MapNode node : chain){
            if(node.key == key){
                return node.value;
            }
        }
        return null;
    }
    public int computeHash(int num){
        return num%bucketSize;
    }
}
class MapNode{
    int key, value;
    public MapNode(int key, int value){
        this.key = key;
        this.value = value;
    }
}