class Solution {
    public int maxConsecutiveAnswers(String s, int k) {
        int i = 0;
        int countT = 0, countF = 0;
        int max = 0;
        int ans = 0;

        for (int r = 0; r < s.length(); r++) {
            if (s.charAt(r) == 'T') countT++;
            else countF++;

            max = Math.max(max, Math.max(countT, countF));

            while (r - i + 1 > max + k) {
                if (s.charAt(i) == 'T') countT--;
                else countF--;
                i++;
            }

            ans = Math.max(ans, r - i + 1);
        }
        return ans;
    }
}