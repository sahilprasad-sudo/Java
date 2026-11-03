class TreeNode{
    int val;
    TreeNode left = null;
    TreeNode right = null;
    TreeNode(int val){
        this.val = val;
        this.right = right;
        this.left = left;
    }
}
public class pathSum{
    public static void main(String[] args){
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
    }
    static boolean postOrder(TreeNode root,int target){
        if(root == null){
            return false;
        }
        if(root.left == null && root.right == null){
            return target == root.val;
        }
        boolean leftSum = postOrder(root.left,target-root.val);
        boolean rightSum = postOrder(root.right,target-root.val);
        return leftSum || rightSum;
    }
}