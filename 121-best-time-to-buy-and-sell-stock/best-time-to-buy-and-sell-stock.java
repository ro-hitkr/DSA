class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int maxp = 0;
        int bp = Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            if(bp<prices[i]){
                
                int profit = prices[i] - bp;
                maxp = Math.max(maxp, profit);
            }else{
                bp = prices[i];
            }
        }
        return maxp;

    }
}