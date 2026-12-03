class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        Set<List<Integer>> hs = new HashSet<>();

        for(int i=0;i<n-1;i++){
            HashSet<Integer> seen = new HashSet<>();
            for(int j = i+1;j<n;j++){
                int k = -(nums[i] + nums[j]);
                if(seen.contains(k)){
                    List<Integer> triplet = Arrays.asList(nums[i], nums[j], k);
                    Collections.sort(triplet);
                    hs.add(triplet);
                }
                seen.add(nums[j]);
            }
        }
        return new ArrayList<>(hs);
    }
}