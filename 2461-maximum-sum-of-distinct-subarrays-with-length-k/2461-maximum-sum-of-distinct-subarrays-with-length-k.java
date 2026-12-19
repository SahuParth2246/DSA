class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        long ans = 0, sum = 0;
        Set<Integer> window = new HashSet<>();
        int l = 0;

        for (int r = 0; r < nums.length; r++) {
            // shrink from the left until nums[r] is no longer a duplicate
            while (window.contains(nums[r])) {
                window.remove(nums[l]);
                sum -= nums[l];
                l++;
            }

            window.add(nums[r]);
            sum += nums[r];

        
            if (r - l + 1 == k) {
                ans = Math.max(ans, sum);
                
                window.remove(nums[l]);
                sum -= nums[l];
                l++;
            }
        }
        return ans;
    }
}