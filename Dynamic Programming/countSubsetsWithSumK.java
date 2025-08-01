import java.util.*;
public class countSubsetsWithSumK {
    public int solve(int index,int[] nums,int target,int[][] dp){
        if(target==0) return 1;
        if(target<0) return 0;
        if(index==nums.length-1){
            if(nums[index]==target) return 1;
            else return 0;
        }
        if(dp[index][target]!=-1) return dp[index][target];
        return dp[index][target]=solve(index+1,nums,target-nums[index],dp)+solve(index+1,nums,target,dp);
    }
    public static int countSubsets(int[] nums,int target){
        int n=nums.length;
        int[][] dp=new int[n][target+1];
        // for(int it[]:dp){
        //     Arrays.fill(it,-1);
        // }
        // int ans=solve(0,nums,target,dp);
        // return ans;
        for(int i=0;i<n;i++){
            dp[i][0]=1;
        }
        dp[0][nums[0]]=1;
        for(int i=1;i<n;i++){
            for(int j=1;j<=target;j++){
                int take=(j>=nums[i])?dp[i-1][j-nums[i]]:0;
                dp[i][j]=dp[i-1][j ]+take;
            }
        }
        return dp[n-1][target];
    }
    public static void main(String[] args) {
        int nums[]={4,3,2,3,5,2,1};
        System.out.println(countSubsets(nums, 5));
    }
}
