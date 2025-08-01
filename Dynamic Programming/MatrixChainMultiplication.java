import java.util.*;
public class MatrixChainMultiplication {
    public static int solve(int i,int j,int[] arr,int[][] dp){
        if(i==j) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        int ans=Integer.MAX_VALUE;
        for(int k=i;k<=j-1;k++){
            int operations=arr[i-1]*arr[j]*arr[k]+solve(i, k, arr,dp)+solve(k+1, j, arr,dp);
            ans=Math.min(ans,operations);
        }
        return dp[i][j]=ans;
    }
    public static int minOperations(int[] arr){
        int n=arr.length;
        int dp[][]=new int[n][n];
        // for(int it[]:dp){
        //     Arrays.fill(it,-1);
        // }
        // int ans=solve(1,n-1,arr,dp);
        // return ans;
        for(int i=0;i<n;i++) dp[i][i]=0;
        for(int i=n-1;i>=1;i--){
            for(int j=i+1;j<n;j++){
                int ans=Integer.MAX_VALUE;
                for(int k=i;k<=j-1;k++){
                    int operations=arr[i-1]*arr[j]*arr[k]+dp[i][k]+dp[k+1][j];
                    ans=Math.min(ans,operations);
                }
                dp[i][j]=ans;
            }
        }
        return dp[1][n-1];
    }
    public static void main(String[] args) {
        int arr[]={10,20,30,40,50};
        System.out.println(minOperations(arr));
    }
}
