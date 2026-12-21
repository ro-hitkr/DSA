class Solution {
    public String longestCommonPrefix(String[] strs) {
/*         int n = strs.length;
        StringBuilder sb = new StringBuilder();
       String first = strs[0];
       for(int i=0;i<first.length();i++){
        char c = first.charAt(i);

        for(int j = 1;j<strs.length;j++){
            if(i>=strs[j].length() || strs[j].charAt(i)!=c){
                return sb.toString();
            }
        }
        sb.append(c);
       }
        return sb.toString();
 */



        StringBuilder sb = new StringBuilder();
        int n = strs.length;
        String first = strs[0];
        for(int i=0;i<first.length();i++){
            char ch = first.charAt(i);

            for(int j=1;j<strs.length;j++){
                if(i>=strs[j].length()||strs[j].charAt(i)!=ch){
                    return sb.toString();
                }
             
                }
                    sb.append(ch);
        }
        return sb.toString();
    }
}