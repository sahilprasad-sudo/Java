

class TreeNode{
    int val;
    TreeNode left = null;
    TreeNode right = null;
    TreeNode(int val){
        this.val = val;
        this.right = null;
        this.left = null;
    }
}

public class countTheSum{
    public static void main(String[] args){
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        
        int totalSum = postOrder(root);
        System.out.println(totalSum);
        
    }
    static int postOrder(TreeNode root){
        if(root == null){
            return 0;
        }
        int leftSum = postOrder(root.left);
        int rightSum = postOrder(root.right);
        return leftSum+rightSum+root.val;
    }
}