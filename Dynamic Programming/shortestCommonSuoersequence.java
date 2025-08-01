public class shortestCommonSuoersequence {
    public static int solve(int i,int j,String s1,String s2){
        if(i<0){
            return j-0+1;
        }
        if(j<0){
            return i-0+1;
        }
        if(s1.charAt(i)==s2.charAt(j))return 1+solve(i-1,j-1,s1,s2);
        else{
            return Math.min(1+solve(i-1,j,s1,s2),1+solve(i, j-1, s1, s2));
        }
    } 
    public static String shortestCommonSupersequence(String str1, String str2) {
        int n=str1.length();
        int m=str2.length();
        int dp[][]=new int[n+1][m+1];
        for(int j=0;j<=m;j++){
            dp[0][j]=j;
        }
        for(int i=0;i<=n;i++){
            dp[i][0]=i;
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(str1.charAt(i-1)==str2.charAt(j-1)){
                    dp[i][j]=1+dp[i-1][j-1];
                }
                else{
                    dp[i][j]=Math.min(1+dp[i-1][j],1+dp[i][j-1]);
                }
            }
        }   
        int row=n,col=m;
        String ans="";
        while(row>0 && col>0){
            if(str1.charAt(row-1)==str2.charAt(col-1)){
                ans=str1.charAt(row-1)+ans;
                row--;
                col--;
            }
            else{
                if(dp[row-1][col]<dp[row][col-1]){
                    ans=str1.charAt(row-1)+ans;
                    row--;
                } 
                else{
                     ans=str2.charAt(col-1)+ans;
                     col--;
                }
            }
        }
        if(row>0) ans=str1.substring(0,row)+ans;
        if(col>0) ans=str2.substring(0,col)+ans;
        return ans;
    }
    public static void main(String[] args) {
        System.out.println(shortestCommonSupersequence("abac", "cab"));
    }

}
