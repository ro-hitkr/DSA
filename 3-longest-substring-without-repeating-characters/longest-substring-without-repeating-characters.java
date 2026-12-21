class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length(), ans = 0, fp = 0, sp = 0;
        HashMap<Character,Integer> hm = new HashMap<>();
        
        while(sp<n){
            addtomap(hm, s.charAt(sp));
            while(fp<sp && !isValid(hm)){
                deletefromap(hm,s.charAt(fp));
                fp++;
            }
            int len = sp-fp+1;
            ans = Math.max(ans,len);
            sp++;

        }
        return ans;
        
            }
       private static void addtomap(HashMap<Character,Integer> hm, char ch){
        hm.put(ch, hm.getOrDefault(ch,0)+1);
       }
       private static void deletefromap(HashMap<Character,Integer> hm, char ch){
        hm.put(ch, hm.get(ch)-1);
       }
       private static boolean isValid(HashMap<Character,Integer> hm){
        for(char ch:hm.keySet()){
            if(hm.get(ch)>1){
                return false;
            }
        }
        return true;
       }
}