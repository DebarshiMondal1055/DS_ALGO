public class BuyAndSellStockes3 {
    public static int solve(int index,int buy,int k,int[] prices,int[][][] dp){
        if(k==0) return 0;
        if(index==prices.length) return 0;
        if(dp[index][buy][k]!=-1) return dp[index][buy][k]; 
        int profit=0;
        if(buy==0){
            int take=-prices[index]+solve(index+1, 1, k, prices,dp);
            int leave=solve(index+1,0,k,prices,dp);
            profit=Math.max(take,leave);
        }
        else{
            int sell=prices[index]+solve(index+1,0,k-1,prices,dp);
            int notSell=solve(index+1, 1, k, prices,dp);
            profit=Math.max(sell,notSell);
        }
        return dp[index][buy][k]=profit;
    }
    public static int maxProfit(int[] prices) {
        int n=prices.length;
        int dp[][][]=new int[n+1][2][3];
        // for(int i=0;i<n;i++){
        //     for(int j=0;j<2;j++){
        //         for(int k=0;k<3;k++){
        //             dp[i][j][k]=-1;
        //         }
        //     }
        // }
        // int ans=solve(0,0,2,prices,dp);
        // return ans; 
        for(int i=n-1;i>=0;i--){
            for(int j=0;j<2;j++){
                for(int k=1;k<3;k++){
                    int profit=0;
                    if(j==0){
                        profit=Math.max(-prices[i]+dp[i+1][1][k],dp[i+1][j][k]);
                    }
                    else{
                        profit=Math.max(prices[i]+dp[i+1][0][k-1],dp[i+1][j][k]);
                    }
                    dp[i][j][k]=profit;
                }
            }
        }
        return dp[0][0][2];
    }    
    public static void main(String[] args) {
        int[] prices = {3,3,5,0,0,3,1,4};
        System.out.println(maxProfit(prices));
    }
}
