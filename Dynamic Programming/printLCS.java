public class printLCS {
    public static String solve(int i,int j,String s1,String s2){
        if(i<0 || j<0) return "";
        if(s1.charAt(i)==s2.charAt(j)) return solve(i-1,j-1,s1,s2)+s1.charAt(i);
        else{
            String newS1=solve(i-1,j,s1,s2);
            String newS2=solve(i,j-1,s1,s2);
            return (newS1.length()>newS2.length())?newS1:newS2;
        }
    }
    public static String getLCS(String s1,String s2){
        int n1=s1.length();
        int n2=s2.length();
        int dp[][]=new int[n1+1][n2+1];
        // return solve(n1-1,n2-1,s1,s2);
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
        int row=n1;
        int col=n2;
        String ans="";
        while(row>0 && col>0){
            if(s1.charAt(row-1)==s2.charAt(col-1)){
                ans=s1.charAt(row-1)+ans;
                row--;
                col--;
            }
            else{
                if(dp[row-1][col]>dp[row][col-1]){
                    row--;
                }
                else col--;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        System.out.println(getLCS("abede", "bdgek"));
    }
}
