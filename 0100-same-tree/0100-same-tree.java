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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if(p == null && q == null) return true;
        else if((p== null && q != null) || ( p!= null && q == null)) return false;
        Queue<TreeNode> queueQ = new LinkedList<>();
        Queue<TreeNode> queueP = new LinkedList<>();

        queueP.offer(p);
        queueQ.offer(q);
        while(!queueP.isEmpty() && !queueQ.isEmpty()){
            for(int i=0;i< queueP.size(); i++ ){
            TreeNode P = queueP.poll();
            TreeNode Q = queueQ.poll();
            if(P == null && Q == null) continue;
            if( P == null || Q == null || P.val != Q.val) return false;
            queueP.offer(P.left);
            queueP.offer(P.right);
            queueQ.offer(Q.left);
            queueQ.offer(Q.right);
            }
        }
        return true;
    }
}