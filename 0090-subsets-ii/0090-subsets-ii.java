class Solution {
    public void fun(int idx, ArrayList<Integer> list, List<List<Integer>> res, int[] nums){
        if(idx == nums.length){
            res.add(new ArrayList<>(list));
            return;
        }
        fun(idx + 1, list, res, nums);
        list.add(nums[idx]);
        fun(idx + 1, list, res, nums);
        list.removeLast();
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        fun(0, new ArrayList<Integer>(), res , nums);
        Set<List<Integer>> set = new HashSet<>(res);
        List<List<Integer>> ans = new ArrayList<>(set);
        return ans;
    }
}