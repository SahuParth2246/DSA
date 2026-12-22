class Solution {
    public long countSubarrays(int[] nums, long k) {
        long count = 0;
        long sum = 0;
        long pro = 0;
        int low = 0;
        for(int high = 0;high<nums.length;high++){
            sum+=nums[high];
            pro= sum*(high-low+1);
            while(pro>=k){
                sum-=nums[low];
                low++;
                pro = sum*(high-low+1);

            }
            count += (high - low + 1);
        }
        return count;
    }
}