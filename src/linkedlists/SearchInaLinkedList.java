package linkedlists;

public class SearchInaLinkedList {
    public static void main(String[] args) {
        Node one = new Node(1);
        Node two = new Node(2);
        Node three = new Node(3);
        Node four = new Node(4);
        one.next = two;two.next = three; three.next = four;
        System.out.println(search(one,3));
        System.out.println(searchRec(one,3));
    }
    static int search(Node head, int target){
        Node node = head;
        int pos = 1;
        while(null != node){
            if(node.val == target){
                return pos;
            }
            pos++;
            node = node.next;
        }
        return -1;
    }
    static int searchRec(Node head, int target){
        if(null == head){return -1;}
        if(head.val == target){
            return 1;
        }
        int res = searchRec(head.next,target);
        return res == -1?-1:res+1;
    }
}
class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
    }
}