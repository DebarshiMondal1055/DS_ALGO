import java.util.*;
public class minimumCostToCutStick {
    public static int solve(int i,int j,List<Integer> cuts,int[][] dp){
        if(i>j) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        int ans=Integer.MAX_VALUE;
        for(int k=i;k<=j;k++){
            int cost=cuts.get(j+1)-cuts.get(i-1)+solve(i, k-1, cuts,dp)+solve(k+1,j,cuts,dp);
            ans=Math.min(ans,cost);
        }
        return dp[i][j]=ans;

    }
    public static int minCost(int n, int[] cuts) {
        Arrays.sort(cuts);
        ArrayList<Integer> nums=new ArrayList<>();
        nums.add(0);
        for(int it:cuts)nums.add(it);
        nums.add(n);
        int m=nums.size();
        int dp[][]=new int[m][m];
        // for(int it[]:dp){
        //     Arrays.fill(it,-1);
        // }
        // int ans=solve(1,nums.size()-2,nums,dp);
        // return ans;
        for(int i=0;i<m;i++){
            for(int j=0;j<m;j++){
                if(i>j) dp[i][j]=0;
            }
        }

        for(int i=m-1;i>=1;i--){
            for(int j=0;j<=m-2;j++){
                if(i>j) continue;
                int ans=Integer.MAX_VALUE;
                for(int k=i;k<=j;k++){
                    int cost=nums.get(j+1)-nums.get(i-1)+dp[i][k-1]+dp[k+1][j];
                    ans=Math.min(ans,cost);
                }
                dp[i][j]=ans;   
            }
        }
        return dp[1][m-2];
    }    
    public static void main(String[] args) {
        int cuts[]={1,3,4,5};
        System.out.println(minCost(7, cuts));
    }
}
