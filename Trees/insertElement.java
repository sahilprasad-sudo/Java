import java.util.*;

class TreeNode{
    int val;
    TreeNode left = null;
    TreeNode right = null;
    TreeNode(int val){
        this.val = val;
        this.left = null;
        this.right = null;
    }
}

public class insertElement{
    public static void main(String args[]){
        TreeNode root = new TreeNode(8);
        root.left = new TreeNode(3);
        root.right = new TreeNode(10);
        root.left.left = new TreeNode(1);
        root.right.right = new TreeNode(14);
        root = insertIntoBST(root, 5);
        System.out.println(root);

    }
    static TreeNode insertIntoBST(TreeNode root,int target){
        if(root == null){
            return new TreeNode(target);
        }
        if(target < root.val){
            root.left = insertIntoBST(root.left, target);
        }
        else{
            root.right = insertIntoBST(root.right, target);
        }
        return root;
    }
}