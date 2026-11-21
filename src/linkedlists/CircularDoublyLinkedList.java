package linkedlists;

public class CircularDoublyLinkedList {
    public static void main(String[] args) {
        ListNode node1 = new ListNode(1), node2 = new ListNode(2), node3 = new ListNode(3), node4 = new ListNode(4);
        node1.next = node2;node2.next = node3;node3.next = node4;node4.next = node1;
        node4.prev = node3;node3.prev = node2;node2.prev= node1;node1.prev = node4;
        print(node1);
        node1 = insertAtBegin(node1,0);
        print(node1);
        node1 = insertAtEnd(node1,5);
        print(node1);
    }
    static ListNode insertAtEnd(ListNode head, int val){
        ListNode result = new ListNode(val);
        if(null == head){
            result.next = result;
            result.prev = result;
            return result;
        }
        result.next = head;
        head.prev.next = result;
        result.prev = head.prev;
        head.prev = result;
        return head;
    }
    static ListNode insertAtBegin(ListNode head, int val){
        ListNode result = new ListNode(val);
        if(null == head){
            result.next = result;
            result.prev = result;
            return result;
        }
        result.prev = head.prev;
        result.next = head;
        head.prev.next = result;
        head.prev = result;
        return result;
    }
    static void print(ListNode head){
        if(null == head){return;}
        ListNode node = head.next;
        System.out.print(head.val+"<->");
        while (node.next != head){
            System.out.print(node.val + "<->");
            node = node.next;
        }
        System.out.println(node.val);
    }
}
