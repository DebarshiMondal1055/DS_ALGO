import java.util.Arrays;

public class minPartitions {
    public static boolean isPal(String s){
        int i=0;
        int j=s.length()-1;
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }
    public static int solve(int i,String s,int[] dp){
        int minCost=Integer.MAX_VALUE;
        if(i==s.length()) return 0;
        if(dp[i]!=-1) return dp[i];
        for(int j=i;j<s.length();j++){
            if(isPal(s.substring(i,j+1))){
                int cost=1+solve(j+1,s,dp);
                minCost=Math.min(minCost,cost);
            }
        }
        return dp[i]=minCost;
    }
    public static int minCost(String s){
        int n=s.length();
        int dp[]=new int[n+1];
        // Arrays.fill(dp,-1);
        // int ans=solve(0,s,dp);
        // return ans-1;

        for(int i=n-1;i>=0;i--){
            int minCost=Integer.MAX_VALUE;
            for(int j=i;j<s.length();j++){
                if(isPal(s.substring(i,j+1))){
                    int cost=1+dp[j+1];
                    minCost=Math.min(minCost,cost);
                }
            }
            dp[i]=minCost;  
        }
        return dp[0]-1;
    }
    public static void main(String[] args) {
        System.out.println(minCost("aabb"));        
    }

}
