import java.util.*;
public class minEnergyFrogJump {
    public int solve(int index,int[] heights,int[] dp){
        if(index==heights.length-1) return 0;
        if(index==heights.length-2) return heights[heights.length-1]-heights[heights.length-2];
        if(dp[index]!=-1) return dp[index];
        return dp[index]= Math.min(Math.abs(heights[index+1]-heights[index])+solve(index+1,heights,dp),Math.abs(heights[index+2]-heights[index])+solve(index+2,heights,dp));
    }
    public int minEnergy(int[] heights){
        int dp[]=new int[heights.length+1];
        Arrays.fill(dp,-1);
        int ans=solve(0,heights,dp);
        return ans;
    }
    public static void main(String[] args) {
    
   } 
}
