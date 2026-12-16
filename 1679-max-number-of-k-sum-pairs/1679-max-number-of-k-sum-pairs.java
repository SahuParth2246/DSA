class Solution {
    public int maxOperations(int[] nums, int k) {
        Arrays.sort(nums);
        if(nums.length<=1)return 0;
        int left = 0;
        int right = nums.length-1;
        int count = 0;
        while(left<right){
            int sum = nums[left]+nums[right];
            if(sum==k){
                count++;
                right--;
                left++;
            }
            else if(sum>k){
                right--;
            }
            else{
                left++;
            }
        }
        return count;

    }
}