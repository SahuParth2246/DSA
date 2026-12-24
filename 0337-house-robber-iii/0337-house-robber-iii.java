class Solution {
    public int rob(TreeNode root) {
        return solve(root, new HashMap<>());
    }

    private int solve(TreeNode node, HashMap<TreeNode, Integer> map) {
        if (node == null) return 0;
        if (map.containsKey(node)) return map.get(node);

        int take = node.val;
        if (node.left != null) {
            take += solve(node.left.left, map) + solve(node.left.right, map);
        }
        if (node.right != null) {
            take += solve(node.right.left, map) + solve(node.right.right, map);
        }

        int skip = solve(node.left, map) + solve(node.right, map);

        int ans = Math.max(take, skip);
        map.put(node, ans);
        return ans;
    }
}