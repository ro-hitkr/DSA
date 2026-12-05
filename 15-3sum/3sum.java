class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        HashSet<List<Integer>> hs = new HashSet<>();
       int lp = 0;
       int rp = nums.length-1;
        for(int i = 0;i<n;i++){
            Set<Integer> seen = new HashSet<>();
        for(int j = i+1;j<n;j++){
            int third = -(nums[i] + nums[j]);
            if(seen.contains(third)){
                List<Integer> list = Arrays.asList(nums[i], nums[j], third);
                Collections.sort(list);
                hs.add(list);
            }
            seen.add(nums[j]);
        }
       }
       return new ArrayList<>(hs);
    }
}