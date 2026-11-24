package linkedlists;

public class LinkedList<I extends Number> {
    public static void main(String[] args) {
        Node one = new Node(1);
        Node two = new Node(2);
        Node three = new Node(3);
        Node four = new Node(4);
        one.next = two;two.next = three; three.next = four;
        Node rev = reverse(one);
        print(rev);
        System.out.println();
        rev = reverseRecursion1(rev);
        print(rev);
        System.out.println();
        rev = reverseRecursion2(rev,null);
        print(rev);
    }
    static Node reverseRecursion2(Node head, Node prev){
        if(null == head){return prev;}
        Node next = head.next;
        head.next = prev;
        return reverseRecursion2(next,head);
    }
    static Node reverseRecursion1(Node head){
        if(null == head || null == head.next){return head;}
        Node revHead = reverseRecursion1(head.next);
        Node revTail = head.next;
        revTail.next = head;
        head.next = null;
        return revHead;
    }
    static Node reverse(Node head){
        Node node = head, prev = null, next = null;
        while(null != node){
            next = node.next;
            node.next = prev;
            prev = node;
            node = next;
        }
        return prev;
    }
    static void print(Node node){
        if(null == node){
            System.out.println();return;}
        if(null == node.next){
            System.out.println(node.val);
            return;
        }
        while(null != node){
            if(null != node.next) {
                System.out.print(node.val + "->");
            }else{
                System.out.print(node.val);
            }
            node = node.next;
        }
        System.out.println();
    }
}
