public class longestCommonSubstring {
    public static int longestSubstring(String s1,String s2){
        int n=s1.length();
        int m=s2.length();
        int[][] dp=new int[n+1][m+1];

        int ans=0;
        for(int row=1;row<=n;row++){
            for(int col=1;col<=m;col++){
                if(s1.charAt(row-1)==s2.charAt(col-1)){
                    dp[row][col]=1+dp[row-1][col-1];
                    ans=Math.max(ans,dp[row][col]);
                }
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        System.out.println(longestSubstring("abcd", "abzd"));
    }
}
