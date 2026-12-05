class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        Map<Integer, List<String>> anagrams = new HashMap<>();

        for(String s : strs) {
            int code = getCode(s);
            if(!anagrams.containsKey(code)) {
                anagrams.put(code, new ArrayList<>());
            }
            anagrams.get(code).add(s);
        }

        return new ArrayList<>(anagrams.values());

        
    }

    private int getCode(String s) {
        int[] charMap = new int[26];

        for(char c : s.toCharArray()) {
            charMap[c - 'a']++;
        }

        return Arrays.hashCode(charMap);
    }
}
