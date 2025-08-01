import java.util.Arrays;

public class longestCommonSubsequence {
    public int solve(int i,int j,String s1,String s2,int[][] dp){
        if(i<0 || j<0) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        if(s1.charAt(i)==s2.charAt(j)) return dp[i][j]=1+solve(i-1, j-1, s1, s2,dp);
        else{
            return dp[i][j]=Math.max(solve(i-1,j,s1,s2,dp),solve(i, j-1, s1, s2,dp));
        }
    }
    public static int lcs(String s1,String s2){
        int n1=s1.length();
        int n2=s2.length();
        int dp[][]=new int[n1+1][n2+1];
        // for(int it[] :dp){
        //     Arrays.fill(it,-1);
        // }
        // int ans=solve(n1-1,n2-1,s1,s2,dp);
        // return ans;
        for(int i=0;i<=n1;i++){
            dp[i][0]=0;
        }
        for(int j=0;j<=n2;j++){
            dp[0][j]=0;
        }
        for(int i=1;i<=n1;i++){
            for(int j=1;j<=n2;j++){
                if(s1.charAt(i-1)==s2.charAt(j-1)){
                    dp[i][j]=1+dp[i-1][j-1];
                }
                else{
                    dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
                }
            } 
        }
        return dp[n1][n2];
    }
    public static void main(String[] args) {
        System.out.println(lcs("adebc","dcadb"));
    }
}
