class Solution {
    public void fun(int idx, ArrayList<Integer> list, List<List<Integer>> res, int[] nums, int target){
        if(target == 0){
            res.add(new ArrayList<>(list));
            return;
        }
        if(idx >= nums.length || target < 0){
            return;
        }
        fun(idx + 1, list, res, nums, target);
        list.add(nums[idx]);
        fun(idx, list, res, nums, target - nums[idx]);
        list.removeLast();
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        fun(0, new ArrayList<>(), res, candidates, target);
        return res;
    }
}