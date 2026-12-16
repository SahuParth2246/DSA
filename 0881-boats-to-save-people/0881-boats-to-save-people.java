class Solution {
    public int numRescueBoats(int[] arr, int limit) {
        Arrays.sort(arr);
        int left = 0;
        int right = arr.length-1;
        int boat = 0;
        while(left<=right){
            if(left==right){
                boat++;
                break;
            }
            if(arr[right]==limit){
                boat++;
                right--;
            }
            if(arr[right]+arr[left]>limit){
                boat++;
                right--;
            }else{
                boat++;
                right--;
                left++;
            }
        }
        return boat;
    }
}