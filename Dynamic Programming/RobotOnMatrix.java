import java.lang.reflect.Array;
import java.util.Arrays;

public class RobotOnMatrix {
    public int solve(int row,int col,int[][] dp){
        if(row==0 || col==0) return 1;
        if(dp[row][col]!=-1)return dp[row][col];
        return dp[row][col]=solve(row-1,col,dp)+solve(row,col-1,dp);
    }
    public int countWays(int n,int m){
        int dp[][]=new int[n][m];
        for(int[] it:dp){
            Arrays.fill(it, -1);
        }
        // int ans=solve(n-1,m-1,dp);
        // return ans;
        for(int col=0;col<n;col++) dp[0][col]=1;
        for(int row=0;row<m;row++) dp[row][0]=1;
        for(int i=1;i<m;i++){
            for(int j=1;i<n;j++){
                dp[i][j]=dp[i-1][j]+dp[i][j-1];
            }
        }
        return dp[n-1][m-1];
    }
    public static void main(String[] args) {
        
    }
}
