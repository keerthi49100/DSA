package linkedlists;

import static linkedlists.LinkedList.print;

public class RemoveDuplicatesInSortedList {
    public static void main(String[] args) {
        Node one = new Node(1);
        Node two = new Node(1);
        Node three = new Node(3);
        Node four = new Node(3);
        Node five = new Node(5);
        Node six = new Node(5);
        Node seven = new Node(7);
        Node eight = new Node(8);
        Node nine = new Node(9);
        Node ten = new Node(10);
        Node eleven = new Node(11);
        Node twelve = new Node(12);
        Node thirteen = new Node(13);
        Node fourteen = new Node(14);
        one.next = two;two.next = three; three.next = four;four.next = five; five.next = six; six.next = seven; seven.next = eight;
        eight.next = nine;nine.next = ten;ten.next = eleven;eleven.next = twelve; twelve.next = thirteen; thirteen.next = fourteen;
        print(one);
        one = removeDuplicates(one);
        print(one);
    }
    static Node removeDuplicates(Node head){
        if(null == head || null == head.next){return head;}
        Node node = head;
        while(null != node && null != node.next){
            if(node.val == node.next.val){
                node.next = node.next.next;
            }else {
                node = node.next;
            }
        }
        return head;
    }
}
