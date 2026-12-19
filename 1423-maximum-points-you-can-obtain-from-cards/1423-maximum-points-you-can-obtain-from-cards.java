class Solution {
    public int maxScore(int[] nums, int k) {
        int r = nums.length-k;
        int l = nums.length-k;
        int sum = 0;
        int ans = 0;
        while(l<=nums.length){
            sum+=nums[r%nums.length];
            if(r-l+1==k){
                ans=Math.max(ans,sum);
                sum-=nums[l%nums.length];
                l++;
            }
            r++;
        }
        return ans;
    }
}