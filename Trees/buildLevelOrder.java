import java.util.*;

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
public class buildLevelOrder{
    public static void main(String args[]){
         Integer[] input = {1, 2, 3, null, 4, 5, null};

        TreeNode root = buildLevelOrder(input);

        printLevelOrder(root);

    }

    static TreeNode buildLevelOrder(Integer arr[]){
        if(arr[0] == null || arr == null){
            return null;
        }
        TreeNode root = new TreeNode(arr[0]);
        Queue<TreeNode>q = new ArrayDeque<>();
        int i = 1;
        int n = arr.length;
        q.offer(root);
        while(!q.isEmpty() && i<n){
            TreeNode p = q.poll();
            if(arr[i] != null){
                p.left = new TreeNode(arr[i]);
                q.offer(p.left);
            }
            i++;
            if(arr[i] != null && i<n){
                p.right = new TreeNode(arr[i]);
                q.offer(p.right);
            }
            i++;
        }
        return root;
    }

    static void printLevelOrder(TreeNode root){
        if(root == null){
            System.out.println("Empty Tree");
            return;
        }
        Queue<TreeNode>q = new ArrayDeque<>();
        q.offer(root);

        while(!q.isEmpty()){
            int levelSize = q.size();
            for (int i = 0; i < levelSize; i++) {
                TreeNode curr = q.poll();
                System.out.print(curr.val + "Current Value ");
                if(curr.left != null){
                    q.offer(curr.left);
                }
                if(curr.right != null){
                    q.offer(curr.right);
                }
            }
            System.out.println();
        }

    }
}
