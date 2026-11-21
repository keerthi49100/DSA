package linkedlists;

public class ReverseKLinkedList {
    public static void main(String[] args) {
        Node one = new Node(1);
        Node two = new Node(2);
        Node three = new Node(3);
        Node four = new Node(4);
        Node five = new Node(5);
        Node six = new Node(6);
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
        one = reverseK(one,3);
        print(one);
    }
    static void print(Node node){
        if(null == node){return;}
        while(null != node){
            System.out.print(node.val+" ");
            node = node.next;
        }
        System.out.println();
    }
    static Node reverseK(Node head, int k){
        if(null == head || null == head.next){return head;}
        Node node = head, prevFirst = null;
        boolean isFirstPass = true;
        while(null != node) {
            int count = 0;
            Node first = node, prev = null, next = null;
            while (null != node && count < k) {
                next = node.next;
                node.next = prev;
                prev = node;
                node = next;
                count++;
            }
            if(isFirstPass){
                head = prev;
                isFirstPass = false;
            }else{
                prevFirst.next = prev;
            }
            prevFirst = first;
        }
        return head;
    }
    static Node reverseKRec(Node head, int k){
        if(null == head || null == head.next){return head;}
        Node node = head, prev = null, next = null;
        int count = 0;
        while (null != node && count < k){
            next = node.next;
            node.next = prev;
            prev = node;
            node = next;
            count++;
        }
        head.next = reverseKRec(next,k);
        return prev;
    }
    static Node reverseKAltRec(Node head, int k, boolean rev){
        if(null == head || null == head.next){return head;}
        if(rev){
            Node node = head, prev = null, next = null;
            int count = 0;
            while (null != node && count < k){
                next = node.next;
                node.next = prev;
                prev = node;
                node = next;
                count++;
            }
            head.next = reverseKAltRec(next,k,false);
            return prev;
        }else{
            Node node = head, prev = null;
            int count = 0;
            while (null != node && count < k){
                prev = node;
                node = node.next;
                count++;
            }
            Node result = null;
            if(null != node) {
                result = reverseKAltRec(node, k, true);
                prev.next = result;
            }
            return head;
        }
    }
}
