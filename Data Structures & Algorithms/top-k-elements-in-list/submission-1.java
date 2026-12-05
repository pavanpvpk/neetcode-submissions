class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> freqMap = new HashMap<>();

        for(int n : nums) {
            freqMap.put(n, freqMap.getOrDefault(n,0)+1);
        }

        List<List<Integer>> buckets = new ArrayList<>(nums.length+1);


        for(int i = 0; i <= nums.length; i++) {
            buckets.add(new ArrayList<>());
        }

        for(Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            int key = entry.getKey();
            int val = entry.getValue();

            buckets.get(val).add(key);
        }

        int[] result = new int[k];
        int idx = 0;

        for(int i = buckets.size()-1; i >= 0; i--) {
            for(int n : buckets.get(i)) {
                result[idx++] = n;
                if(idx == k) {
                    return result;
                }
            }
        }

        return result;     
    }
}
