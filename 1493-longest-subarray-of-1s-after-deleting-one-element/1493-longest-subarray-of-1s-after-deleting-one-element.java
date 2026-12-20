class Solution {
    public int longestSubarray(int[] nums) {
        int count = 0;
        int len = 0;
        int ans = 0;
        int low = 0;
        for(int high = 0; high<nums.length;high++){
            if(nums[high]==0)count++;
            while(count>1){
                if(nums[low]==0)count--;
                low++;
            }
            len = high-low;
            ans = Math.max(ans,len);
        }
        return ans;
    }
}