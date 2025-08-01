public class BestTimeToBuyAndSellStock {
    public int maxProfit(int[] prices){
        int n=prices.length;
        int maxSell=prices[n-1];
        int ans=Integer.MIN_VALUE;
        for(int i=n-2;i>=0;i--){
            ans=Math.max(ans,maxSell-prices[i]);
            maxSell=Math.max(maxSell,prices[i]);
        }
        return (ans<0)?0:ans;
    }
    public static void main(String[] args) {
        
    }    
}
