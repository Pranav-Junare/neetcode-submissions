/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    List<Integer> res;
    HashMap<TreeNode, TreeNode> parent;
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {

        res = new ArrayList<>();
        parent = new HashMap<>();

        buildParent(root, null);
        dfs(target,null, k, 0);
        return res;
    }
    void buildParent(TreeNode child, TreeNode paren){

        if(child == null)return;
        parent.put(child, paren);

        buildParent(child.left, child);
        buildParent(child.right, child);

    }
    void dfs(TreeNode node, TreeNode prev, int k, int dist){
        if(node == null) return;
        
        if(k==dist) {
            res.add(node.val);
            return;
        }

        if(node.left!=prev){
            dfs(node.left, node, k, dist+1);
        }
        if(node.right!=prev){
            dfs(node.right, node, k, dist+1);
        }

        TreeNode par = parent.get(node);

        if(par!=prev){
            dfs(par, node, k, dist+1);
        }

    }
    
}