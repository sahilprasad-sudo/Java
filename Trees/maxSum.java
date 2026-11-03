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
public class maxSum{
    public static void main(String[] args){
        int max = 0;
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        int result = postOrder(root);
        System.out.println(result);
    }
    static int postOrder(TreeNode root){
        if(root == null){
            return 0;
        }
        int leftSum = postOrder(root.left);
        int rightSum = postOrder(root.right);
        return Math.max(leftSum,rightSum)+root.val;
    }
}