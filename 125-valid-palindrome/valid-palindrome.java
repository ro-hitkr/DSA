class Solution {
    public boolean isPalindrome(String s) {
        int n = s.length();
        int st = 0;
        int end = s.length()-1;
     while(st<=end){
        char leftch = Character.toLowerCase(s.charAt(st));
        char rightch = Character.toLowerCase(s.charAt(end));

        if(!Character.isLetterOrDigit(leftch)){
            st++;
        }else if(!Character.isLetterOrDigit(rightch)){
            end--;
        }else if(leftch != rightch){
            return false;
        }else{
            st++;
            end--;
        }
     }
     return true;
    }
}