class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String, List<String>> anagrams = new HashMap<>();

        for(String s : strs) {
            String code = getCode(s);
            if(!anagrams.containsKey(code)) {
                anagrams.put(code, new ArrayList<>());
            }
            anagrams.get(code).add(s);
        }

        return new ArrayList<>(anagrams.values());

        
    }

    private String getCode(String s) {
        int[] count = new int[26];

        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        StringBuilder sb = new StringBuilder();

       for (int num : count) {
            sb.append(num).append('#'); // delimiter avoids ambiguity
        }

        return sb.toString();
    }
}
