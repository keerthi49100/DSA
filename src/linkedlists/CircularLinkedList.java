package linkedlists;

public class CircularLinkedList {
    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = head;
        traversal(head);
        printList(head);
        Node result = insertAtBeginEfficient(head, 0);
        printList(result);
        head = insertAtEndEfficient(head,5);
        printList(head);
        head = deleteHeadEfficient(head);
        printList(head);
        head = deleteKth(head,3);
        printList(head);
    }
    static Node deleteKth(Node head, int k){
        if(null == head || head.next == head){
            return null;
        }
        if(k == 1){
            head.val = head.next.val;
            head.next = head.next.next;
            return head;
        }
        Node node = head;
        while(k > 2){
            node = node.next;
            k--;
        }
        node.next = node.next.next;
        return head;
    }
    static Node deleteHeadEfficient(Node head){
        if(null == head || head.next == head){return null;}
        head.val = head.next.val;
        head.next = head.next.next;
        return head;
    }
    static Node deleteHead(Node head){
        if(null == head || head.next == head){return null;}
        Node node = head.next;
        while(node.next != head){
            node = node.next;
        }
        Node result = head.next;
        node.next = result;
        head.next = null;
        return result;
    }
    static Node insertAtEndEfficient(Node head, int val){
        Node result = new Node(val);
        if(null == head){
            result.next = result;
            return result;
        }
        int value = head.val;
        Node next = head.next;
        result.next = next;
        head.next = result;
        result.val = value;
        head.val = val;
        return result;
    }
    static Node insertAtEnd(Node head, int val){
        Node result = new Node(val);
        if(null == head){
            result.next = result;
            return result;
        }
        Node node = head.next;
        while(node.next != head){
            node = node.next;
        }
        node.next = result;
        result.next = head;
        return head;
    }
    static Node insertAtBeginEfficient(Node head, int val){
        Node result = new Node(val);
        if(null == head){
            result.next = result;
            return result;
        }
        int headValue = head.val;
        Node next = head.next;
        head.next = result;
        result.next = next;
        result.val = headValue;
        head.val = val;
        return head;
    }
    static Node insertAtBegin(Node head, int val){
        Node result = new Node(val);
        if(null == head){
            result.next = result;
            return result;
        }
        Node node = head.next;
        while(node.next != head){
            node = node.next;
        }
        node.next = result;
        result.next = head;
        return result;
    }
    static void printList(Node head){
        if(null == head){return;}
        Node node = head;
        do{
            if(head != node.next) {
                System.out.print(node.val + "->");
            }else{
                System.out.print(node.val);
            }
            node = node.next;
        }while(node != head);
        System.out.println();
    }
    static void traversal(Node head){
        if(null == head){return;}
        Node node = head.next;
        System.out.print(head.val+"->");
        while(node != head){
            if(head != node.next) {
                System.out.print(node.val + "->");
            }else{
                System.out.print(node.val);
            }
            node = node.next;
        }
        System.out.println();
        //System.out.print(node.val);
    }
}
