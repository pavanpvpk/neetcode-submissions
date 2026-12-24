class Solution {
    public int lengthOfLongestSubstring(String s) {

        Set<Character> set = new HashSet<>();

        int left = 0, longest = 0;

        for(int right = 0; right < s.length(); right++) {
            char rc = s.charAt(right);
            while(left < right && set.contains(rc)) {
                char lc = s.charAt(left);
                set.remove(lc);
                left++;
            }
            set.add(rc);
            longest = Math.max(longest, right-left+1);
        }

        return longest;
        
    }
}
