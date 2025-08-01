public class wildcardMathing {
    public static boolean solve(int i,int j,String s1,String s2){
        if(i<0 && j<0) return true;
        if(i<0 && j>=0) return false;
        if(j<0 && i>=0){
            for(int index=0;index<=i;index++){
                if(s1.charAt(index)!='*') return false;
            }
            return true;
        }
        if(s1.charAt(i)==s2.charAt(j)) return solve(i-1,j-1,s1,s2);
        else if(s1.charAt(i)!=s2.charAt(j) && s1.charAt(i)=='?'){
            return solve(i-1,j-1,s1,s2);
        }
        else if(s1.charAt(i)!=s2.charAt(j) && s1.charAt(i)=='*'){
            return solve(i-1,j-1,s1,s2)|| solve(i,j-1,s1,s2);
        }
        else return false;
    }
    public static boolean isMatch(String s1,String s2){
        int n=s1.length();
        int m=s2.length();
        // return solve(n-1,m-1,s1,s2);
        boolean flag=true;
        boolean dp[][]=new boolean[n+1][m+1];
        dp[0][0]=true;
        for(int i=1;i<=n;i++){
            if(s1.charAt(i-1)!='*'){
                flag=false;
            }
            dp[i][0]=flag;
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(s1.charAt(i-1)==s2.charAt(j-1)){
                    dp[i][j]=dp[i-1][j-1];
                }
                else if(s1.charAt(i-1)!=s2.charAt(j-1) && s1.charAt(i-1)=='?'){
                    dp[i][j]=dp[i-1][j-1];
                }
                else if(s1.charAt(i-1)!=s2.charAt(j-1) && s1.charAt(i-1)=='*'){
                    dp[i][j]=dp[i-1][j-1]||dp[i][j-1];
                }
                else dp[i][j]=false;
            }
        }
        return dp[n][m];
    }
    public static void main(String[] args) {
        System.out.println(isMatch("ab*cd", "abdefcd"));
    }
}
