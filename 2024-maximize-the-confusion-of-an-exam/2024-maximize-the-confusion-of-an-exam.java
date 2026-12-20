class Solution {
    public int maxConsecutiveAnswers(String s, int k) {
        int i = 0;
        int max = 0;
        int ans = 0;
        HashMap<Character, Integer> map = new HashMap<>();

        for (int r = 0; r < s.length(); r++) {
            char rightChar = s.charAt(r);
            map.put(rightChar, map.getOrDefault(rightChar, 0) + 1);
            max = Math.max(max, map.get(rightChar));

            while (r - i + 1 > max + k) {
                char leftChar = s.charAt(i);
                map.put(leftChar, map.get(leftChar) - 1);
                i++;
            }

            ans = Math.max(ans, r - i + 1);
        }
        return ans;
    }
}