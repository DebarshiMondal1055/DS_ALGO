import static java.lang.Math.*;
import java.util.*;
public class coinChange {
    public int solve(int index,int[] coins,int target,int[][] dp){
        if(target==0) return 0;
        if(index==0){
            if(target%coins[index]==0) return target/coins[index];
            else return Integer.MAX_VALUE;
        }
        if(dp[index][target]!=-1) return dp[index][target];
        int take=Integer.MAX_VALUE;
        if(coins[index]<=target) take=1+solve(index,coins,target-coins[index],dp);
        int notTake=solve(index-1,coins,target,dp);
        return dp[index][target]=min(take,notTake);
    }
    public static int minCoins(int[] coins,int target){
        int n=coins.length;
        int[][] dp= new int[n][target+1];
        // for(int[] it:dp){
        //     Arrays.fill(it,-1);
        // }
        // int ans=solve(n-1,coins,target,dp);
        // return ans;

        for(int i=0;i<n;i++){
            dp[i][0]=0;
        }
        for(int j=1;j<=target;j++){
            if(j%coins[0]==0)dp[0][j]=j/coins[0];
        }
        for(int i=1;i<n;i++){
            for(int j=1;j<=target;j++){
                int take=(coins[i]<=j)?1+dp[i][j-coins[i]]:Integer.MAX_VALUE;
                dp[i][j]=min(dp[i-1][j],take);
            }
        }
        return dp[n-1][target];
    }
    public static void main(String[] args) {
        int coins[]={1,2,3};
        System.out.println(minCoins(coins, 7));
    }
}
