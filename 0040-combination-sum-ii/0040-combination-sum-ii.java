class Solution {
    public void fun(int idx, ArrayList<Integer> list, List<List<Integer>> res, int[] candi, int target){
        if(target == 0){
            res.add(new ArrayList<>(list));
            return;
        }
        // fun(idx + 1, list, res, candi, target);
        // fun(idx, list, res, candi, target);
        // list.removeLast();

        for(int i = idx; i < candi.length; i++){
            if(i > idx && candi[i] == candi[i - 1]){
                continue;
            }
            if(target < 0){
                break;
            }
            list.add(candi[i]);
            fun(i + 1, list, res, candi, target - candi[i]);
            list.remove(list.size() - 1);
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> res = new ArrayList<>();
        fun(0, new ArrayList<>(), res, candidates, target);
        return res;
    }
}