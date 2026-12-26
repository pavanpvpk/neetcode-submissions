class Solution {
    List<List<Integer>> result = new ArrayList<>();
    private int target;
    
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        this.target = target;
        backtrack(nums, 0, new ArrayList<>(), 0);
        return result;        
    }


    private void backtrack(int[] nums, int start, List<Integer> path, int sum) {

        if(sum > this.target) {
            return;
        }

        if(sum == this.target) {
            result.add(new ArrayList<>(path));
            return;
        }

        for(int i = start; i < nums.length; i++) {
            path.add(nums[i]);
            backtrack(nums, i, path, sum+nums[i]);
            path.remove(path.size()-1);
        }
    }
}
