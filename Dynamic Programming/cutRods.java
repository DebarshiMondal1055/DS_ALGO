import java.util.*;
import static java.lang.Math.*;
public class cutRods {
    public static int solve(int index,int totalLength,int[] prices,int[][] dp){
        if(totalLength==0) return 0;
        if(index==0){
            return prices[0]*totalLength;
        }
        if(dp[index][totalLength]!=-1) return dp[index][totalLength];
        int take=Integer.MIN_VALUE;
        if(index+1<=totalLength) take=prices[index]+solve(index,totalLength-index-1,prices,dp);
        int notTake=solve(index-1,totalLength,prices,dp);
        return max(take,notTake);
    }
    public static int maxCost(int[] prices,int length){
        int n=prices.length;
        int dp[][]=new int[n][length+1];
        // for(int[] it:dp){
        //     Arrays.fill(it,-1);
        // }
        // int ans=solve(n-1,length,prices,dp);
        // return ans;
        for(int i=0;i<n;i++){
            dp[i][0]=0;
        }
        for(int j=1;j<=length;j++){
            dp[0][j]=prices[0]*j;
        }
        for(int i=1;i<n;i++){
            for(int j=1;j<=length;j++){
                int take=(i+1<=j)?prices[i]+dp[i][j-i-1]:Integer.MIN_VALUE;
                dp[i][j]=max(dp[i-1][j],take);
            }
        }
        return dp[n-1][length];
    }
    public static void main(String[] args) {
        int prices[]={2,5,7,8,10};
        System.out.println(maxCost(prices, 5));
    }
}
