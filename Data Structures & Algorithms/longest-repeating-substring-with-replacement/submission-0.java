class Solution {
    public int characterReplacement(String s, int k) {

        int left = 0, longest = 0, maxCount = 0;

        int[] freqMap = new int[26];


        for(int right = 0; right < s.length(); right++) {

            char rc = s.charAt(right);
            freqMap[rc - 'A']++;
            maxCount = Math.max(maxCount, freqMap[rc - 'A']);

            while((right-left+1)-maxCount > k) {
                char lc = s.charAt(left);
                freqMap[lc - 'A']--;
                left++;
            }

            longest = Math.max(longest, right-left+1);
        }

        return longest;
        
    }
}
