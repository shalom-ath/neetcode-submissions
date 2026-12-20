/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {

    int maxdiameter = 0;

    public int diameterOfBinaryTree(TreeNode root) {

        getheight(root);

        return maxdiameter;
        
    }

    public int getheight(TreeNode node){

        if(node == null) return 0;

        int leftheight = getheight(node.left);
        int rightheight = getheight(node.right);

        maxdiameter = Math.max(maxdiameter, leftheight + rightheight);

        return Math.max(leftheight, rightheight) + 1;
    }
}
