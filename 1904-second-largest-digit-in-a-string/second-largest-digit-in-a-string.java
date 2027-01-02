class Solution {
    public int secondHighest(String s) {
        int firstLargest = -1;
        int secLargest = -1;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int d = ch-'0';
                if(d>firstLargest){
                    secLargest = firstLargest;
                    firstLargest = d;
                }else if(d<firstLargest && d>secLargest){
                    secLargest = d;
                }
            }
        }
        return secLargest;
    }
}