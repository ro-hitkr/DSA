class Solution {
    public int[] searchRange(int[] nums, int target) {
        int leftp = findleft(nums,target);
        int rightp = findright(nums,target);

        int ans[] = new int[2];
        ans[0] = leftp;
        ans[1]=rightp;
        return ans;
    }
    public static int findleft(int nums[], int target){
        int st = 0, end = nums.length-1;
        int ans = -1;

        while(st<=end){
            int mid = (st+end)/2;
        if(nums[mid] < target){
            st = mid+1;
        }else if(nums[mid] > target){
            end = mid-1;
        }else{
            ans = mid;
            end = mid-1;
        }
        }
        return ans;
    }
    public static int findright(int nums[], int target){
        int st = 0, end = nums.length-1;
        int ans = -1;

        while(st<=end){
            int mid = (st+end)/2;
        if(nums[mid] < target){
            st = mid+1;
        }else if(nums[mid] > target){
            end = mid-1;
        }else{
            ans = mid;
            st = mid+1;
        }
        }
        return ans;
    }
}