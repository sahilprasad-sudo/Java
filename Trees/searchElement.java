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

public class searchElement{
    public static void main(String args[]){
        TreeNode root = new TreeNode(8);
        root.left = new TreeNode(3);
        root.right = new TreeNode(10);
        root.left.left = new TreeNode(1);
        root.right.right = new TreeNode(14);
        System.out.println(inorderSearch(root, 05) == 1 ? "True" : "False");
    }
    static int inorderSearch(TreeNode root,int target){
        if(root == null){
            return -1;
        }
        if(root.val == target){
            return 1;
        }
        if(target<root.val){
            return inorderSearch(root.left, target);
        }
        else{
            return inorderSearch(root.right, target);
        }
        
    }
}