package linkedlists;

public class DoublyLinkedList {
    public static void main(String[] args) {
        ListNode node1 = new ListNode(1), node2 = new ListNode(2), node3 = new ListNode(3), node4 = new ListNode(4);
        node1.next = node2;node2.next = node3;node3.next = node4;
        node4.prev = node3;node3.prev = node2;node2.prev= node1;
        ListNode node0 = insertAtBegin(node1,0);
        print(node0);
        System.out.println();
        node0 = insertAtEnd(node0,5);
        print(node0);
        ListNode reverse = reverseEfficient(node0);
        System.out.println();
        print(reverse);
        ListNode del = deleteAtBegin(reverse);
        System.out.println();
        print(del);
        ListNode delLast = deleteAtLast(del);
        System.out.println();
        print(delLast);
    }
    static ListNode deleteAtBegin(ListNode head){
        if(null == head || null == head.next){return null;}
        ListNode result = head.next;
        result.prev = null;
        head.next = null;
        return result;
    }
    static ListNode deleteAtLast(ListNode head){
        if(null == head || null == head.next){return null;}
        ListNode node = head;
        while (null != node.next){
            node = node.next;
        }
        node.prev.next = null;
        node.prev = null;
        return head;
    }
    static ListNode insertAtBegin(ListNode head, int val){
        ListNode result = new ListNode(val);
        if(null == head){return result;}
        result.next = head;
        head.prev = result;
        return result;
    }
    static ListNode insertAtEnd(ListNode head, int val){
        ListNode result = new ListNode(val);
        if(null == head){return result;}
        ListNode node = head;
        while(null != node.next){
            node = node.next;
        }
        node.next = result;
        result.prev = node;
        return head;
    }
    static ListNode reverseEfficient(ListNode head){
        if(null == head || null == head.next){return head;}
        ListNode node = head, prev = null;
        while(null != node){
            prev = node.prev;
            node.prev = node.next;
            node.next = prev;
            node = node.prev;
        }
        return prev.prev;
    }
    static ListNode reverse(ListNode head){
        if(null == head || null == head.next){return head;}
        ListNode prev = null, next = null, node = head;
        while(null != node){
            next = node.next;
            node.next = prev;
            prev = node;
            node = next;
        }
        node = prev; next = null;
        ListNode res = prev;
        while(null != node){
            prev = node.prev;
            node.prev = next;
            next = node;
            node = prev;
        }
        return res;
    }
    static void print(ListNode node){
        if(null == node){return;}
        if(null == node.next){
            System.out.print(node.val);
            return;
        }
        System.out.print(node.val+"<->");
        print(node.next);
    }
}
class ListNode{
    int val;
    ListNode next, prev;
    public ListNode(int val){
        this.val = val;
    }
}