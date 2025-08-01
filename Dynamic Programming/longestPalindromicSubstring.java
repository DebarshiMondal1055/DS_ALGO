public class longestPalindromicSubstring {
    public static String longestPalindrome(String s1){
        StringBuilder S1=new StringBuilder(s1);
        String s2=S1.reverse().toString();
        int n=s1.length();
        int m=s2.length();
        int[][] dp=new int[n+1][m+1];
        int ans=0;
        int mrow=-1,mcol=-1;
        for(int row=1;row<=n;row++){
            for(int col=1;col<=m;col++){
                if(s1.charAt(row-1)==s2.charAt(col-1)){
                    dp[row][col]=1+dp[row-1][col-1];
                    if(dp[row][col]>ans){
                        ans=dp[row][col];
                        mrow=row;
                        mcol=col;
                    }
                }
            }
        }

        
    }
    public static void main(String[] args) {
        System.out.println(longestPalindrome("bbabcbcab"));
    }
}
