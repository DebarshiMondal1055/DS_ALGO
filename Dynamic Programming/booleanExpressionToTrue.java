import java.util.*;
public class booleanExpressionToTrue {
    public static int solve(int i,int j,int isTrue,String expression,int[][][] dp){
        if(i>j) return 0;
        if(i==j){
            if(expression.charAt(i)=='T') return (isTrue==1)?1:0;
            else return (isTrue==0)?1:0;
        }
        if(dp[i][j][isTrue]!=-1) return dp[i][j][isTrue];
        int ways=0;
        for(int k=i+1;k<j;k+=2){
            if(expression.charAt(k)=='&'){
                ways+=(solve(i,k-1,1,expression,dp)*solve(k+1, j, 1, expression,dp));
            }
            else if(expression.charAt(k)=='|'){
                ways+=(solve(i,k-1,1,expression,dp)*solve(k+1, j, 1, expression,dp)+
                solve(i,k-1,1,expression,dp)*(solve(k+1,k,1,expression,dp)+solve(k+1, j, 0, expression,dp))+
                solve(i,k-1,0,expression,dp)*solve(k+1, j, 1, expression,dp));
            }
            else {
                ways+=(solve(i,k-1,1,expression,dp)*solve(k+1, j, 0, expression,dp)+
                solve(i,k-1,0,expression,dp)*solve(k+1, j, 1, expression,dp));
            }

        }
        return dp[i][j][isTrue]=ways;
    }
    public static int countWayToTrue(String expression){
        int n=expression.length();
        int dp[][][]=new int[n][n][2];
        for(int[][] it1:dp){
            for(int it2[]:it1){
                Arrays.fill(it2,-1);
            }
        }
        int ans=solve(0,n-1,1,expression,dp);
        return ans;
    }
    public static void main(String[] args) {
        String s="F|T^F";
        System.out.println(countWayToTrue(s));

    }
}
