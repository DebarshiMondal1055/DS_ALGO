public class editDistance {
    public static int solve(int i,int j,String s1,String s2){
        if(i<0) return j+1; 
        if(j<0) return i+1;
        if(s1.charAt(i)==s2.charAt(j)){
            return solve(i-1,j-1,s2,s2);
        }
        else{
            return Math.min(1+solve(i-1,j,s1,s2),Math.min(1+solve(i-1,j-1,s1,s2),1+solve(i,j-1,s1,s2)));
        }
    }
    public static int minOperations(String s1,String s2){
        int n=s1.length();
        int m=s2.length();
        // int ans=solve(n-1,m-1,s1,s2);
        // return ans;
        int dp[][]=new int[n+1][m+1];
        for(int i=0;i<=n;i++) dp[i][0]=i+1;
        for(int j=0;j<=m;j++) dp[0][j]=j+1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(s1.charAt(i-1)==s2.charAt(j-1)){
                    dp[i][j]=dp[i-1][j-1];
                }
                else{
                    dp[i][j]=Math.min(1+dp[i-1][j-1],Math.min(dp[i-1][j],dp[i][j-1]));
                }
            }
        }
        return dp[n][m];
    }
    public static void main(String[] args) {
        System.out.println(minOperations("horse", "ros"));
    }   
}
