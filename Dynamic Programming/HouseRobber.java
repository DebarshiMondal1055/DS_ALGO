import java.util.*;
public class HouseRobber {
    public int solve(int index,int[] houses,int[] dp){
        if(index==houses.length-1) return houses[index];
        if(index>=houses.length) return 0;
        if(dp[index]!=-1) return dp[index];
        int take=houses[index]+solve(index+2,houses,dp);
        int leave=0+solve(index+1,houses,dp);
        return dp[index]=Math.max(take, leave);
    }
    public int maxMoney(int houses[]){
        if(houses.length==1) return houses[0];
        int dp[]=new int[houses.length];
        Arrays.fill(dp,-1);
        dp[0]=houses[0];
        dp[1]=Math.max(houses[0],houses[1]);
        for(int i=2;i<houses.length;i++){
            dp[i]=Math.max(houses[i]+dp[i-2],dp[i-1]);
        }
        // int ans=solve(0,houses,dp);
        return dp[houses.length-1];
    }
    public static void main(String[] args) {

    }

}
