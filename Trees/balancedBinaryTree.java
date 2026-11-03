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
public class balancedBinaryTree{
    public static void main(String[] args){
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        int out = postOrder(root);
        if(out!=-1){
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }
    }
    static int postOrder(TreeNode root){
        if(root == null){
            return 0;
        }
        int leftHeight = postOrder(root.left);
        if(leftHeight == -1){
            return -1;
        }
        int rightHeight = postOrder(root.right);
        if(rightHeight == -1){
            return -1;
        }
        if(Math.abs(leftHeight-rightHeight)>1){
            return -1;
        }
        return Math.max(leftHeight,rightHeight)+1;
    }
}