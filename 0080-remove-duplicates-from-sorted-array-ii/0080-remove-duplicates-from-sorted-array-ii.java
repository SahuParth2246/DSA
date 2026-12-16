class Solution {
    public int removeDuplicates(int[] nums) {
        int fast = 0;
        int slow = 0;
        while (fast < nums.length) {
            int val = nums[fast];
            int count = 0;
            while (fast < nums.length && nums[fast] == val) {
                fast++;
                count++;
            }
            for (int k = 0; k < Math.min(2, count); k++) {
                nums[slow++] = val;
            }
        }
        return slow;
    }
}