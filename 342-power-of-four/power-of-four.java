class Solution {
    public boolean isPowerOfFour(int n) {
        if(n<=0)
            return false;
        return func(n);
    }
    public boolean func(int n){
        if(n == 1) return true;
        if(n == 0 || n%4!=0)
            return false;

        return func(n/4);
    }
}