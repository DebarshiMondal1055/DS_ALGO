import java.util.*;
public class minimumFallingPathSum {
    public int solve(int row,int col,int[][] matrix,int[][] dp){
        int n=matrix.length;
        if(col<0 || col>=n) return 100001;
        if(row==n-1)return matrix[row][col];
        if(dp[row][col]!=-1) return dp[row][col];
        int way1=matrix[row][col]+solve(row+1,col,matrix,dp);
        int way2=matrix[row][col]+solve(row+1,col-1,matrix,dp);
        int way3=matrix[row][col]+solve(row+1,col+1,matrix,dp);
        return dp[row][col]=Math.min(way1,Math.min(way2,way3));
    }
    public int minFallingPathSum(int[][] matrix) {
        int n=matrix.length;
        // int ans=Integer.MAX_VALUE;
        // for(int j=0;j<n;j++){
        //     int dp[][]=new int[n][n];
        //     for(int it[]:dp){
        //         Arrays.fill(it,-1);
        //     }
        //     ans=Math.min(ans,solve(0,j,matrix,dp));
        // }    
        // return ans;
        int dp[][]=new int[n][n];
        for(int j=0;j<n;j++) dp[0][j]=matrix[0][j];

        for(int i=1;i<n;i++){
            for(int j=0;j<n;j++){
                int up=dp[i-1][j];
                int topLeft=(j-1>=0)?dp[i-1][j-1]:Integer.MAX_VALUE;
                int topRight=(j+1<n)?dp[i-1][j+1]:Integer.MAX_VALUE;
                dp[i][j]=matrix[i][j]+Math.min(up,Math.min(topLeft,topRight));
            }
        }
        int ans=Integer.MAX_VALUE;
        for(int it: dp[n-1]){
            ans=Math.min(it,ans);
        }
        return ans;
    }
    public static void main(String[] args) {
        
    }
}
