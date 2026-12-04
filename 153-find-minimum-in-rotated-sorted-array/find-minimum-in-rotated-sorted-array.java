class Solution {
    public int findMin(int[] nums) {
        int n = nums.length;
        int max = Integer.MAX_VALUE;
        for(int i = 0;i<nums.length;i++){
            for(int j = 0;j<nums.length;j++){
                if(nums[j] < max){
                    max = nums[j];
                }
            }
        }
        return max;
    }
}