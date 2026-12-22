class Solution {
    public void fun(int idx, ArrayList<Integer> list, List<List<Integer>> res, int[] nums){
        if(idx == nums.length){
            res.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[idx]);
        fun(idx + 1, list, res, nums);
        list.removeLast();
        fun(idx + 1, list, res, nums);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();

        fun(0, new ArrayList<Integer>(), res , nums);
        return res;
    }
}