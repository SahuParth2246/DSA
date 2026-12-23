class Solution {
    public int maximumRobots(int[] c, int[] r, long k) {
        int n =c.length;
        int len = 0;
        long sum = 0;
        Deque <Integer> dq = new ArrayDeque<>();
        int low = 0;
        int max =0;
        long ans = 0;
        for(int high = 0;high<n;high++){
            while(!dq.isEmpty()&& c[dq.peekLast()]<=c[high])dq.pollLast();
            dq.offerLast(high);
            sum+=r[high];
            max = c[dq.peekFirst()];
            ans = max+sum*(high-low+1);
            while(!dq.isEmpty() && ans > k){
                sum-=r[low];
                low++;
                if(!dq.isEmpty()&&dq.peekFirst()<low)dq.pollFirst();
                ans = dq.isEmpty() ? 0 : c[dq.peekFirst()] + sum * (high - low + 1);
            }
            len = Math.max(len,high-low+1);
        }
        return len;
    }
}