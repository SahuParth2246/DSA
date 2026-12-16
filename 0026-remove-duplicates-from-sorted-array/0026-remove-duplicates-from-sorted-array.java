class Solution {
    public int removeDuplicates(int[] nums) {
        int fast = 0;
        int slow = 0;
        while(fast<nums.length){
            while(fast<nums.length&&nums[slow]==nums[fast]){
                fast++;
            }
            slow++;
            if(fast==nums.length)break;
            if(fast==slow)continue;
            else nums[slow]=nums[fast];
        }
        return slow;
    }
}