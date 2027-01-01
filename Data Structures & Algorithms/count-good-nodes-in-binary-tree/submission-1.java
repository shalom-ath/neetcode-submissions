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
    public int goodNodes(TreeNode root) {

        return countnodes(root, Integer.MIN_VALUE);
    }

    public int countnodes(TreeNode curr, int maxval){
 
        if(curr == null) return 0;

        int count = 0;

        if(curr.val >= maxval){

            count++;
            maxval = curr.val;
        }

        count += countnodes(curr.left, maxval);
        count += countnodes(curr.right, maxval);

        return count;
    } 
}
