class Solution {
    public int firstMatchingIndex(String s) {
        if(s.length() == 1){
            return 0;
        }

    int n = s.length();
    int fp = 0;
    int sp = s.length()-1;
      while(fp<sp){
      for(int i=0;i<s.length();i++){
        if(s.charAt(i) == s.charAt(n-i-1)){
            return i;
        }
        fp++;
        sp--;
      }
      }
      return -1;
    }
}