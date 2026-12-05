class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        Map<Integer, List<String>> map = new HashMap<>();

        for(String s : strs) {
            int code = getCode(s);

            if(!map.containsKey(code)) {
                map.put(code, new ArrayList<String>());
            }

            map.get(code).add(s);
        }

        return new ArrayList<>(map.values());

    }

    private int getCode(String s) {
        int[] count = new int[26];
        for(char c : s.toCharArray()) {
            count[c - 'a']++;
        }

        return Arrays.hashCode(count);
    }
}
