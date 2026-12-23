class Solution {
    public int numSubarrayBoundedMax(int[] nums, int left, int right) {
        int count = 0;
        int lastBad = -1;
        int lastGood = -1;

        for (int high = 0; high < nums.length; high++) {
            if (nums[high] > right) {
                lastBad = high;
            }
            if (nums[high] >= left && nums[high] <= right) {
                lastGood = high;
            }
            if (lastGood > lastBad) {
                count += lastGood - lastBad;
            }
        }
        return count;
    }
}