import java.util.*;
public class FrogJumpsWithJumps {
    public int memoizations(int index,int[] heights,int k,int[] dp){
        if(index==heights.length-1) return 0;
        if(dp[index]!=-1) return dp[index];
        int jumps=Integer.MAX_VALUE;
        for(int i=1;i<=k;i++){
            if(index+i>=heights.length) break;
            jumps=Math.min(jumps,Math.abs(heights[index+i]-heights[index])+memoizations(index+i,heights,k,dp));
        }
        return dp[index]=jumps;
    }
    public int solve(int index,int[] heights,int k){
        if(index==heights.length-1) return 0;
        int jumps=Integer.MAX_VALUE;
        for(int i=1;i<=k;i++){
            if(index+i>=heights.length) break;
            jumps=Math.min(jumps,Math.abs(heights[index+i]-heights[index])+solve(index+i,heights,k));
        }
        return jumps;
    }
    public int minJumps(int heights[],int k){
        int dp[]=new int[heights.length+1];
        Arrays.fill(dp,Integer.MAX_VALUE);
        dp[0]=0;
        for(int i=1;i<heights.length;i++){
            for(int j=1;j<=k;j++){
                if(i-j<0) continue;
                dp[i]=Math.min(dp[i],1+dp[i-j]);
            }
        }
        // int ans=solve(0,heights,k);
        return dp[heights.length];
    }


    public static void main(String[] args) {

    }    
}
