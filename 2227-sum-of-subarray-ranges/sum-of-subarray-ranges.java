class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            int minv=nums[i];
            int maxv=nums[i];
            int curr = i;
            for(int j=i;j<n;j++){
                int end = j;
                minv = Math.min(minv,nums[j]);
                maxv = Math.max(maxv,nums[j]);
                sum+=(long)maxv-minv;
            }
        }
        return sum;
    }
}