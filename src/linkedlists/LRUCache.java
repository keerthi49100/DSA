package linkedlists;

import java.util.HashMap;
import java.util.Map;

public class LRUCache {
    Map<Integer,DLLNode> cache;
    DLLNode queue, tail;
    int size = 0, capacity = 0;
    public LRUCache(int capacity) {
        cache = new HashMap<>();
        size = 0;
        this.capacity = capacity;
    }

    public int get(int key) {
        if(cache.containsKey(key)){
            DLLNode node = cache.get(key);
            this.queue = delete(this.queue,node);
            this.queue = insertAtBegin(this.queue,node);
            return node.value;
        }else{
            return -1;
        }
    }

    public void put(int key, int value) {
        if(this.size < this.capacity){
            if(cache.containsKey(key)){
                DLLNode node = cache.get(key);
                node.value = value;
                this.queue = delete(this.queue, node);
                this.queue = insertAtBegin(this.queue,node);
            }else{
                DLLNode node = new DLLNode(key,value);
                cache.put(key,node);
                this.queue = insertAtBegin(this.queue,node);
                this.size++;
            }
        }else{
            if(cache.containsKey(key)){
                DLLNode node = cache.get(key);
                node.value = value;
                this.queue = delete(this.queue,node);
                this.queue = insertAtBegin(this.queue,node);
            }else{
                cache.remove(this.tail.key);
                System.out.println(key+"-"+this.tail.value);
                this.queue = deleteAtEnd(this.queue,this.tail);
                DLLNode node = new DLLNode(key,value);
                cache.put(key,node);
                this.queue = insertAtBegin(this.queue,node);
            }
        }
    }
    public DLLNode insertAtBegin(DLLNode head, DLLNode node){
        if(null == head){
            this.queue = node;
            this.tail = node;
            return node;
        }
        head.prev = node;
        node.next = head;
        return node;
    }
    public DLLNode delete(DLLNode head, DLLNode node){
        if(node == this.tail){return deleteAtEnd(head,node);}
        if(head == node){
            this.queue = this.queue.next;
            if(this.tail == node){
                this.tail = this.tail.prev;
            }
            return this.queue;
        }
        DLLNode prev = node.prev, next = node.next;
        prev.next = next;
        next.prev = prev;
        return head;
    }
    public DLLNode deleteAtEnd(DLLNode head, DLLNode tail){
        if(null == head || null == tail){return null;}
        if(head == tail){
            this.tail = null;
            this.queue = null;
            return null;
        }
        this.tail = this.tail.prev;
        return head;
    }
}
class DLLNode{
    DLLNode next, prev;
    int value, key;
    DLLNode(int key, int value){
        this.key = key;
        this.value = value;
    }
}
