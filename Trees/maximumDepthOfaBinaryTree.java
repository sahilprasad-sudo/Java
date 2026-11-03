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
public class maximumDepthOfaBinaryTree {
    public static void main(String[] args) {
        
    }
    static int preorder(TreeNode root){
        if(root == null){
            return 0;
        }
        int leftHeight = preorder(root.left);
        int rightHeight = preorder(root.right);
        return Math.max(leftHeight,rightHeight)+1;
    }
     
}