class Solution {

    List<List<Integer>> result = new ArrayList<>();
    private int target;
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        this.target = target;

        Arrays.sort(candidates);

        backtrack(candidates, 0, new ArrayList<>(), 0);

        return result;
    }

    private void backtrack(int[] candidates, int start, List<Integer> path, int sum) {
        if(sum > target) {
            return;
        }

        if(sum == target) {
            result.add(new ArrayList<>(path));
            return;
        }

        for(int i = start; i < candidates.length; i++) {
    
            if(i > start && candidates[i-1] == candidates[i]) {
                continue;
            }
            path.add(candidates[i]);
            backtrack(candidates, i+1, path, sum+candidates[i]);
            path.remove(path.size()-1);
        }
    }
}
