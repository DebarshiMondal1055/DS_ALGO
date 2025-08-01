import java.util.Arrays;

public class minimumPathSum {
    public int solve(int row,int col,int[][] matrix,int[][] dp){
        if(row==0 && col==0) return matrix[row][col];
        if(row<0 || col<0) return 0;
        if(dp[row][col]!=-1) return dp[row][col];
        return dp[row][col]=Math.min(dp[row][col]+solve(row-1,col,matrix,dp),solve(dp[row][col]+row,col-1,matrix,dp));
    }
    public int minimumSum(int[][] matrix){
        int n=matrix.length;
        int m=matrix[0].length;
        int[][] dp=new int[n][m];
        // for(int it[]:dp){
        //     Arrays.fill(it, -1);                 for memoization
        // }
        // int ans=solve(n-1,m-1,matrix,dp);
        // return ans;

        dp[0][0]=matrix[0][0];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i==0 && j==0) continue;
                int up=(i-1>=0)?dp[i-1][j]:0;
                int left=(j-1>=0)?dp[i][j-1]:0;
                dp[i][j]=matrix[i][j]+Math.min(up,left);
            }
        }
        return dp[n-1][m-1];
    }
    public static void main(String[] args) {
        
    }
}
