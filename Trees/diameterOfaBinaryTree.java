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
public class diameterOfaBinaryTree{
    int maxDiameter = 0;
    public static void main(String args[]){

    }
    public int checkDiameter(TreeNode root){
        if(root == null){
            return maxDiameter;
        }
        int leftHeight = checkDiameter(root.left);
        int rightHeight = checkDiameter(root.right);
        maxDiameter = Math.max(maxDiameter,leftHeight+rightHeight);
        return Math.max(leftHeight,rightHeight)+1;
    }
}
