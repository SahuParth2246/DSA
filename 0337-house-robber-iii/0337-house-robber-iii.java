// class Solution {
//     public int rob(TreeNode root) {
//         return solve(root, new HashMap<>());
//     }

//     public int solve(TreeNode node, HashMap<TreeNode, Integer> map) {
//         if (node == null) return 0;
//         if (map.containsKey(node)) return map.get(node);

//         int take = node.val;
//         if (node.left != null) {
//             take += solve(node.left.left, map) + solve(node.left.right, map);
//         }
//         if (node.right != null) {
//             take += solve(node.right.left, map) + solve(node.right.right, map);
//         }

//         int skip = solve(node.left, map) + solve(node.right, map);

//         int ans = Math.max(take, skip);
//         map.put(node, ans);
//         return ans;
//     }
// }

// this soultion gives integer overboxing and hashmap overlaod to soultion we can just use array everytime
class Solution {
    public int rob(TreeNode root) {
        int[] res = solve(root);
        return Math.max(res[0], res[1]);
    }

    private int[] solve(TreeNode node) {
        if (node == null) return new int[]{0, 0};

        int[] left = solve(node.left);
        int[] right = solve(node.right);

        int skip = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);
        int take = node.val + left[0] + right[0];

        return new int[]{skip, take};
    }
}