import java.util.*;
public class LongestIncreasingSubsequence {
    public static int solve(int index,int prev,int[] nums,int[][] dp){
        if(index==nums.length) return 0;
        int take=0;
        if(dp[index][prev+1]!=-1) return dp[index][prev+1];
        if(prev==-1 || nums[index]>nums[prev]){
            take=1+solve(index+1,index,nums,dp);
        }
        int leave=solve(index+1,prev,nums,dp);
        return dp[index][prev+1]=Math.max(take,leave);
    }
    public static int longestSubsequence(int[] nums){
        int n=nums.length;
        // int dp[][]=new int[n+1][n+1];        //tabulation
        // int maxi=0;
        // int row=-1;
        // int col=-1;
        // for(int i=n-1;i>=0;i--){
        //     for(int j=i-1;j>=-1;j--){
        //         int leave=dp[i+1][j+1];
        //         int take=0;
        //         if(j==-1 || nums[i]>nums[j]){
        //             take=1+dp[i+1][i+1];
        //             if(take>maxi){
        //                 maxi=take;
        //                 row=i;
        //                 col=j;
        //             }
        //         }
        //         dp[i][j+1]=Math.max(take,leave);
        //     }
        // }
        int dp[]=new int[n];                //Reduced SC and printing the LIS...
        int hash[]=new int[n];              
        for(int i=0;i<n;i++){
            hash[i]=i;
        }
        List<Integer> subseq=new ArrayList<>();
        Arrays.fill(dp,1);
        int ans=1;
        int index=1;
        for(int i=1;i<n;i++){
            for(int j=i-1;j>=0;j--){
               if(nums[j]<nums[i] && 1+dp[j]>dp[i]){
                    dp[i]=1+dp[j];
                    hash[i]=j;
                }
            }
            if(dp[i]>ans){
                ans=dp[i];
                index=i;
            }
        }
        while(index>=0){
            subseq.addFirst(nums[index]);
            if(hash[index]==index)break;
            index=hash[index];
        }
        System.out.println(subseq);
        return ans;
    }
    public static void main(String[] args) {
        int nums[]={10,9,2,5,3,7,101,18};
        System.out.println(longestSubsequence(nums));
    }
}
