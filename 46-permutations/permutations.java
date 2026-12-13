class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();

        backtrack(ans, new ArrayList<Integer>(), new HashMap<Integer, Boolean>(), 0, nums);
        return ans;
    }
    public void backtrack(List<List<Integer>> ans, List<Integer> curr, HashMap<Integer, Boolean> used, int i, int nums[]){
        if(i==nums.length){
            ans.add(new ArrayList<>(curr));
        }else{
            for(int num:nums){
                if(!used.containsKey(num) || used.get(num)==false){
                    curr.add(num);
                    used.put(num, true);
                    backtrack(ans,curr,used, i+1, nums);
                    curr.remove(curr.size()-1);
                    used.put(num, false);
                }
            }
        }
    }
}