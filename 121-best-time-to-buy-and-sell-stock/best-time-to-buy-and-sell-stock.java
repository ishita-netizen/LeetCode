class Solution {
    public int maxProfit(int[] prices) {
        int m = 0;
        int n = prices.length;
        int min = Integer.MAX_VALUE;
        for(int i = 0 ; i< n; i++){
            if(prices[i]<min){
                min = prices[i];
            }
            else if(prices[i]-min>m){
                m = prices[i]-min;
            }
        }
        return m;
    }
}