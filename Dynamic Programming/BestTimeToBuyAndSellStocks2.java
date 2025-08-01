import java.util.Arrays;

public class bestTimeToBuyAndSellStocks2 {
    public int solve(int index,int buy,int[] prices,int[][] dp){
        if(index==prices.length){
            return 0;
        }
        if(dp[index][buy]!=-1) return dp[index][buy];
        int profit=0;
        if(buy==0){ 
            int take=-prices[index]+solve(index+1,1,prices,dp);
            int leave=solve(index+1,0,prices,dp);
            profit= Math.max(take,leave);
        }
        else{
            int sell=prices[index]+solve(index+1,0,prices,dp);
            int notSell=solve(index+1,1,prices,dp);
            profit= Math.max(sell,notSell);
        }
        return dp[index][buy]= profit;
    }
    public int maxProfit(int[] prices){
        int n=prices.length;
        int [][]dp=new int[n+1][2];
        // for(int it[]:dp){
        //     Arrays.fill(it, -1);
        // }
        // int ans=solve(0,0,prices,dp);
        // return ans;
        dp[n][0]=dp[n][1]=0;
        for(int i=n-1;i>=0;i--){
            for(int j=0;j<2;j++){
                int profit=0;
                if(j==0){
                    profit=Math.max(-prices[i]+dp[i+1][1],dp[i+1][0]);
                }
                else{
                    if(i+2>=n){
                        profit=Math.max(prices[i],dp[i+1][1]);
                    }
                    profit=Math.max(+prices[i]+dp[i+2][0],dp[i+1][1]);
                }
                dp[i][j]=profit;
            }
        }
        return dp[0][0];

    }
    public static void main(String[] args) {
        
    }
}
