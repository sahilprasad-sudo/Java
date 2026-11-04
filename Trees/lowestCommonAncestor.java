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

public class lowestCommonAncestor{
    public static void main(String[] args) {
        
    }
    public TreeNode check(TreeNode root,TreeNode p,TreeNode q){
        if(root == null || root == p || root == q){
            return root;
        }
        TreeNode left = check(root.left, p, q);
        TreeNode right = check(root.right, p, q);
        if( left != null && right != null){
            return root;
        }
        return left != null ? left : right ;
    }
}