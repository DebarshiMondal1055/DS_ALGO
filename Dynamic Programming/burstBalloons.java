import java.util.*;
public class burstBalloons {
    public static int solve(int i,int j,List<Integer> balloons,int[][] dp){
        if(i>j) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        int ans=Integer.MIN_VALUE;
        for(int k=i;k<=j;k++){
            int points=balloons.get(i-1)*balloons.get(k)*balloons.get(j+1)+solve(i,k-1,balloons,dp)+solve(k+1,j,balloons,dp);
            ans=Math.max(ans,points);
        }
        return dp[i][j]=ans;
    }
    public static int maxPoints(int arr[]){
        List<Integer> balloons=new ArrayList<Integer>();
        for(int it:arr){
            balloons.add(it);
        }
        balloons.addFirst(1);
        balloons.addLast(1);
        int n=balloons.size();
        int dp[][]=new int[n][n];
        // for(int it[]:dp){
        //     Arrays.fill(it,-1);
        // }
        // int ans=solve(1,n-2,balloons,dp);
        // return ans;
        for(int i=n-1;i>=1;i--){
            for(int j=0;j<=n-2;j++){
                if(i>
                j) continue;
                int ans=Integer.MIN_VALUE;
                for(int k=i;k<=j;k++){
                    int points=balloons.get(i-1)*balloons.get(k)*balloons.get(j+1)+dp[i][k-1]+dp[k+1][j];
                    ans=Math.max(ans,points);
                }
                 dp[i][j]=ans;
            }
        }
        return dp[1][n-2];
    }
    public static void main(String[] args) {
        int nums[]={3,1,5,8};
        System.out.println(maxPoints(nums));
    }
}
