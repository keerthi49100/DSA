package binarytrees;

public class BinarySearchTree {
    public static void main(String[] args) {

    }
    public TreeNode searchUsingRecursion(TreeNode root, int key){
        if(null == root){return null;}
        if(key == root.data){
            return root;
        }else if(key < root.data){
            return searchUsingRecursion(root.left,key);
        }else{
            return searchUsingRecursion(root.right,key);
        }
    }
    public TreeNode search(TreeNode root, int key){
        if(null == root){return null;}
        while(null != root){
            if(root.data == key){
                return root;
            }else if(root.data < key){
                root = root.right;
            }else{
                root = root.left;
            }
        }
        return null;
    }
    public TreeNode insertUsingRecursion(TreeNode root, int key){
        if(null == root){return new TreeNode(key);}
        if(root.data > key){
            root.left = insertUsingRecursion(root.left,key);
        }else if(root.data < key){
            root.right = insertUsingRecursion(root.right,key);
        }
        return root;
    }
    public TreeNode insert(TreeNode root, int key){
        if(null == root){return new TreeNode(key);}
        TreeNode curr = root, parent = null;
        while(null != curr){
            parent = curr;
            if(curr.data > key){
                curr = curr.left;
            }else if(curr.data < key){
                curr = curr.right;
            }else{
                return root;
            }
        }
        if(null != parent){
            if(parent.data > key){
                parent.left = new TreeNode(key);
            }else{
                parent.right = new TreeNode(key);
            }
        }
        return root;
    }
    public TreeNode delNode(TreeNode root, int key){
        if(null == root){return root;}
        if(root.data > key){
            root.left = delNode(root.left,key);
        }else if(root.data < key){
            root.right = delNode(root.right,key);
        }else{
            if(root.right == null){return root.left;}
            if(root.left == null){return root.right;}
            TreeNode succ = getSucc(root);
            root.data = succ.data;
            root.right = delNode(root.right,succ.data);
        }
        return root;
    }
    public TreeNode getSucc(TreeNode root){
        if(null == root){return root;}
        TreeNode curr = root.right;
        while(null != curr && null != curr.left){
            curr = curr.left;
        }
        return curr;
    }
    TreeNode floor = null;
    public void floorNaive(TreeNode root, int key){
        if(null == root){return;}
        if(root.data == key){floor = root;return;}
        if(root.data < key){
            if(null == floor){
                floor = root;
            }else{
                if(root.data > floor.data){
                    floor = root;
                }
            }
        }
        floorNaive(root.left,key);
        floorNaive(root.right,key);
    }
    public TreeNode floor(TreeNode root, int key){
        if(null == root){return null;}
        TreeNode floor = null;
        while(null != root) {
            if (root.data == key) {
                return root;
            } else if (root.data > key) {
                root = root.left;
            } else {
                floor = root;
                root = root.right;
            }
        }
        return floor;
    }

    public TreeNode ceil(TreeNode root, int key){
        if(null == root){return null;}
        TreeNode ceil = null;
        while(null != root){
            if(root.data == key){
                return root;
            }else if(root.data < key){
                root = root.right;
            }else{
                ceil = root;
                root = root.left;
            }
        }
        return ceil;
    }

    public TreeNode lca(TreeNode root, TreeNode n1, TreeNode n2){
        if(null == root){return null;}
        if(root.data > n1.data && root.data > n2.data){
            return lca(root.left,n1,n2);
        }else if(root.data < n1.data && root.data < n2.data){
            return lca(root.right,n1,n2);
        }
        return root;
    }
}
