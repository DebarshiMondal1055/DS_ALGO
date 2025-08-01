import java.util.*;
import static java.lang.Math.*;
public class Triangle {
    public static int solve(int row,int col,int[][] matrix,int[][] dp){
        if(row==matrix.length-1) return matrix[row][col];
        if(dp[row][col]!=-1) return dp[row][col];
        return dp[row][col]=min(matrix[row][col]+solve(row+1,col,matrix,dp),matrix[row][col]+solve(row+1,col+1,matrix,dp));
    }

    // public int solve(int row,int col,int[][] matrix){
    //     if(row==0 && col==0) return matrix[row][col];
    //     if(col>=row+1 || col<0) return 0;
    //     return min(matrix[row][col]+solve(row-1,col,matrix),matrix[row][col]+solve(row-1,col-1,matrix));
    // }
    public static int minPath(int[][] matrix){
        int n=matrix.length;
        int m=matrix[n-1].length;
        int[][] dp=new int[n][m];
        // for(int it[]:dp){
        //     Arrays.fill(it,-1);
        // }
        // int ans=solve(0,0,matrix,dp);
        // return ans;

        for(int j=0;j<n;j++) dp[n-1][j]=matrix[n-1][j];

        for(int i=n-2;i>=0;i--){
            for(int j=0;j<=i;j++){
                dp[i][j]=min(matrix[i][j]+dp[i+1][j],matrix[i][j]+dp[i+1][j+1]);
            }
        }
        return dp[0][0];
    }
    public static void main(String[] args) {
        int[][] matrix={{1},{2,3},{3,6,7},{8,9,6,10}};
        System.out.println(minPath(matrix));
    }
}
