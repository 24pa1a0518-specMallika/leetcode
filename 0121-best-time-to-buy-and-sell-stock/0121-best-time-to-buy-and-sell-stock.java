class Solution {
    public int maxProfit(int[] prices) {
        int small=prices[0];
        int maxdiff=0;
        for(int i=0;i<prices.length;i++){
            if(small<prices[i]){
                maxdiff=Math.max(maxdiff,prices[i]-small);
            }
            small=Math.min(small,prices[i]);
        }
        return maxdiff;
    }
}