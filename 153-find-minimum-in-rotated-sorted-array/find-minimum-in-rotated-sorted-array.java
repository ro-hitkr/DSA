class Solution {
    public int findMin(int[] nums) {
    
       int l = 0;
       int r = nums.length-1;
       int ans = nums[0];
       while(l<=r){
        int mid = (l+r)/2;
        if(nums[mid] >= nums[0]){
            l = mid + 1;
        }else{
            ans = nums[mid];
         r = mid-1;
        }
       }
       return ans;
    }
}