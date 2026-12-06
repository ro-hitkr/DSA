class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        if(nums1.length>nums2.length){
            return intersect(nums2,nums1);
        }
        HashMap<Integer, Integer> hm = new HashMap<>();
        for(int num:nums1){
            hm.put(num, hm.getOrDefault(num, 0)+1);
        }
       ArrayList<Integer> arr = new ArrayList<>();
       for(int i=0;i<nums2.length;i++){
        int count = hm.getOrDefault(nums2[i], 0);
        if(count>0){
            arr.add(nums2[i]);
            hm.put(nums2[i], count-1);
        }
       }
       int ans[] = new int[arr.size()];
       for(int i=0;i<ans.length;i++){
        ans[i] = arr.get(i);
       }
       return ans;
    }
}