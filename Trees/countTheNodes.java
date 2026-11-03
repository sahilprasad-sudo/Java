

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

public class countTheNodes{
    public static void main(String[] args){
        TreeNode root = new TreeNode(0);
        root.left = new TreeNode(1);
        root.right = new TreeNode(2);
        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(4);
        root.right.left = new TreeNode(5);
        
        int totalNodes = postOrder(root);
        System.out.println(totalNodes);
    }
    static int postOrder(TreeNode root){
        if(root == null){
            return 0;
        }
        int leftCount = postOrder(root.left);
        int rightCount = postOrder(root.right);
        return leftCount + rightCount +1;
    }
}