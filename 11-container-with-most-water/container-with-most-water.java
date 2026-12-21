class Solution {
    public int maxArea(int[] height) {
        int maxw = 0;
        int l = 0;
        int r = height.length-1;
        while(l<r){
            int h = (height[l]<height[r]) ? height[l] :height[r];
            int width = r-l;
            int currw = h*width;

            if(currw>maxw){
                maxw = currw;
            }

            if(height[l]<height[r]){
                l++;
            }else{
                r--;
            }
        }
        return maxw;
    }
}