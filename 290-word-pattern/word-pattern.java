class Solution {
    public boolean wordPattern(String pattern, String s) {
        String str[] = s.split(" ");
        if(str.length!=pattern.length())
        return false;
        HashMap hm = new HashMap();
        for(Integer i=0;i<str.length;i++)
           if(hm.put(pattern.charAt(i),i)!=hm.put(str[i], i))
           return false;
           
        
        return true;

        
    }
}