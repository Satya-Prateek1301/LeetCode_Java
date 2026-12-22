class Solution {
    public void fun(int idx, ArrayList<Integer> list, List<List<Integer>> res, int[] nums) {
        res.add(new ArrayList<>(list));
        for (int i = idx; i < nums.length; i++) {
            if (i > idx && nums[i] == nums[i - 1]){
                continue;
            } 
            list.add(nums[i]);
            fun(i + 1, list, res, nums);
            list.remove(list.size() - 1);
        }
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        fun(0, new ArrayList<>(), res, nums);
        return res;
    }
}