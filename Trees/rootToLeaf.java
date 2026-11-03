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
public class rootToLeaf{
    public static void main(String[] args){
        ArrayList<Integer>list= new ArrayList<>();
    }
    static List preOrder(TreeNode root){
        ArrayList<Integer>innerList = new ArrayList<>();
        if(root == null){
            return innerList;
        }
        if(root.left == null && root.right == null){
            return innerList;
        }
        int left = preOrder(root.left);
        int right = preOrder(root.right);
        innerList.add(root.val);

        return 
    }

}
