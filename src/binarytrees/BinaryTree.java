package binarytrees;

import java.sql.SQLOutput;
import java.util.*;

public class BinaryTree {
    public static void main(String[] args) {
        TreeNode node = new TreeNode(49);
        node.left = new TreeNode(23);
        node.left.left = new TreeNode(19);
        node.left.right = new TreeNode(37);
        node.right = new TreeNode(92);
        node.right.left = new TreeNode(72);
        node.right.right = new TreeNode(98);
        node.right.right.left = new TreeNode(49);
        node.right.right.right = new TreeNode(49);
        node.right.right.right.right = new TreeNode(49);
        inOrder(node);
        System.out.println();
        preOrder(node);
        System.out.println();
        postOrder(node);
        System.out.println();
        System.out.println(height(node));
        printKDistanceFromRoot(node,1);
        System.out.println();
        levelOrderNaive(node);
        System.out.println();
        levelOrder(node);
        System.out.println();
        levelOrderLineByLineUsingNull(node);
        System.out.println();
        levelOrderLineByLine(node);
        System.out.println();
        inOrder(node);
        System.out.println();
        System.out.print(iterativeInOrder(node));
        System.out.println();
        printLeft(node,1);
        System.out.println();
        printLeft2(node,1,new TreeNode(0));
        System.out.println();
        System.out.println(iterativePrintLeft(node));
        System.out.println(childrenSum(node));
        System.out.println(isBalancedNaive(node));
        System.out.println(isBalanced(node));
        System.out.println(maxWidth(node));
        print(binaryTreeToLinkedList(node));
    }
    public static void inOrder(TreeNode root){
        if(null == root){return;}
        inOrder(root.left);
        System.out.print(root.data+" ");
        inOrder(root.right);
    }
    public static void preOrder(TreeNode root){
        if(null == root){return;}
        System.out.print(root.data+" ");
        preOrder(root.left);
        preOrder(root.right);
    }
    public static void postOrder(TreeNode root){
        if(null == root){return;}
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data+" ");
    }
    public static void levelOrderLineByLine(TreeNode root){
        if(null == root){return;}
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            int size = queue.size();
            for(int i = 0; i < size; i++){
                TreeNode node = queue.poll();
                System.out.print(node.data+" ");
                if(null != node.left){
                    queue.offer(node.left);
                }
                if(null != node.right){
                    queue.offer(node.right);
                }
            }
            System.out.println();
        }
    }
    public static void levelOrderLineByLineUsingNull(TreeNode root){
        if(null == root){return;}
        Deque<TreeNode> queue = new ArrayDeque<>();
        TreeNode dummyNode = new TreeNode(Integer.MIN_VALUE);
        queue.offer(root);
        queue.offer(dummyNode);
        while(queue.size() > 1){
            TreeNode curr = queue.poll();
            if(dummyNode == curr){
                System.out.println();
                queue.offer(curr);
            }else{
                System.out.print(curr.data+" ");
                if(null != curr.left){
                    queue.offer(curr.left);
                }
                if(null != curr.right){
                    queue.offer(curr.right);
                }
            }
        }
    }
    public static void levelOrder(TreeNode root){
        if(null == root){return;}
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            TreeNode node = queue.poll();
            System.out.print(node.data+" ");
            if(null != node.left){
                queue.offer(node.left);
            }
            if(null != node.right){
                queue.offer(node.right);
            }
        }
    }
    public static void levelOrderNaive(TreeNode root){
        int height = height(root);
        for(int i = 0; i < height;i++){
            printKDistanceFromRoot(root,i);
        }
    }
    public static List<Integer> iterativeInOrder(TreeNode root){
        if(null == root){return new ArrayList<>();}
        Deque<TreeNode> stack = new ArrayDeque<>();
        List<Integer> inOrder = new ArrayList<>();
        TreeNode curr = root;
        while(null != curr || !stack.isEmpty()){
            while(null != curr){
                stack.push(curr);
                curr = curr.left;
            }
            curr = stack.pop();
            inOrder.add(curr.data);
            curr = curr.right;
        }
        return inOrder;
    }
    public List<Integer> preorderTraversalEfficient(TreeNode root) {
        List<Integer> preOrderResult = new ArrayList<>();
        if(null == root){return preOrderResult;}
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        TreeNode curr = root;
        while(!stack.isEmpty()){
            while(null != curr){
                preOrderResult.add(curr.data);
                if(null != curr.right){
                    stack.push(curr.right);
                }
                curr = curr.left;
            }
            curr = stack.pop();
        }
        return preOrderResult;
    }
    public List<Integer> preorderIterativeTraversal(TreeNode root) {
        List<Integer> preOrderResult = new ArrayList<>();
        if(null == root){return preOrderResult;}
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while(!stack.isEmpty()){
            TreeNode node = stack.pop();
            preOrderResult.add(node.data);
            if(null != node.right){
                stack.push(node.right);
            }
            if(null != node.left){
                stack.push(node.left);
            }
        }
        return preOrderResult;
    }
    public List<Integer> postorderIterativeTraversal(TreeNode root) {
        LinkedList<Integer> postOrderList = new LinkedList<>();
        if(null == root){return postOrderList;}
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while(!stack.isEmpty()){
            TreeNode node = stack.pop();
            postOrderList.addFirst(node.data);
            if(null != node.left){stack.push(node.left);}
            if(null != node.right){stack.push(node.right);}
        }
        return postOrderList;
    }
    public static int height(TreeNode root){
        if(null == root){return 0;}
        return 1 + Math.max(height(root.left),height(root.right));
    }
    public static void printKDistanceFromRoot(TreeNode root, int k){
        if(null == root){return;}
        printKDistanceFromRoot(root.left,k-1);
        if(k == 0){
            System.out.print(root.data+" ");
        }
        printKDistanceFromRoot(root.right,k-1);
    }
    static int maxLevel = 0;
    public static void printLeft(TreeNode root, int level){
        if(null == root){return;}
        if(maxLevel < level){
            maxLevel = level;
            System.out.print(root.data+" ");
        }
        printLeft(root.left,level+1);
        printLeft(root.right,level+1);
    }
    public static void printLeft2(TreeNode root, int level, TreeNode maxLevel){
        if(null == root){return;}
        if(maxLevel.data < level){
            maxLevel.data = level;
            System.out.print(root.data+" ");
        }
        printLeft2(root.left,level+1, maxLevel);
        printLeft2(root.right,level+1,maxLevel);
    }
    public static List<Integer> iterativePrintLeft(TreeNode root){
        if(null == root){
            return new ArrayList<>();
        }
        Queue<TreeNode> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            int size = queue.size();
            for(int i = 0; i < size; i++){
                root = queue.poll();
                if(i == 0){
                    result.add(root.data);
                }
                if(null != root.left){
                    queue.offer(root.left);
                }
                if(null != root.right){
                    queue.offer(root.right);
                }
            }
        }
        return result;
    }
    public static boolean childrenSum(TreeNode root){
        if(null == root){return true;}
        if(null == root.left && null == root.right){return true;}
        int sum = 0;
        if(null != root.left){sum += root.left.data;}
        if(null != root.right){sum += root.right.data;}
        return root.data == sum && childrenSum(root.left) && childrenSum(root.right);
    }
    public static boolean isBalancedNaive(TreeNode root){
        if(null == root){return true;}
        int leftHeight = height(root.left);
        int rightHeight = height(root.right);
        return Math.abs(leftHeight-rightHeight) < 2 && isBalancedNaive(root.left) && isBalancedNaive(root.right);
    }
    public static int isBalanced(TreeNode root){
        if(null == root){return 0;}
        int leftHeight = isBalanced(root.left);
        if(leftHeight == -1){return -1;}
        int rightHeight = isBalanced(root.right);
        if(rightHeight == -1){return -1;}
        if(Math.abs(leftHeight-rightHeight) >= 2){
            return-1;
        }
        return 1 + Math.max(leftHeight,rightHeight);
    }
    public static int maxWidth(TreeNode root){
        if(null == root){return 0;}
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        int maxWidth = 0;
        while(!q.isEmpty()){
            int size = q.size();
            maxWidth = Math.max(maxWidth,size);
            for(int i = 0; i < size; i++){
                TreeNode node = q.poll();
                if(null != node.left){
                    q.offer(node.left);
                }
                if(null != node.right){
                    q.offer(node.right);
                }
            }
        }
        return maxWidth;
    }
    public static TreeNode binaryTreeToLinkedListNaive(TreeNode root){
        if(null == root){return root;}
        List<TreeNode> inOrder = new ArrayList<>();
        inOrder(root,inOrder);
        TreeNode result = inOrder.get(0);
        for(int i = 1; i < inOrder.size(); i++){

            inOrder.get(i-1).right = inOrder.get(i);
            inOrder.get(i).left = inOrder.get(i-1);
        }
        return result;
    }
    static TreeNode prev = null;
    public static TreeNode binaryTreeToLinkedList(TreeNode root){
        if(null == root){return null;}
        TreeNode head = binaryTreeToLinkedList(root.left);
        if(prev == null){
            head = root;
        }else{
            root.left = prev;
            prev.right = root;
        }
        prev = root;
        binaryTreeToLinkedList(root.right);
        return head;
    }
    public static void inOrder(TreeNode root, List<TreeNode> inOrder){
        if(null == root){return;}
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode curr = root;
        while(null != curr || !stack.isEmpty()){
            while(null != curr){
                stack.push(curr);
                curr = curr.left;
            }
            curr = stack.pop();
            inOrder.add(curr);
            curr = curr.right;
        }
    }
    public static void print(TreeNode root){
        while(null != root){
            System.out.print(root.data+" ");
            root = root.right;
        }
        System.out.println();
    }
}
