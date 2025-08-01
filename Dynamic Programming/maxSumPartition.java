import java.util.Arrays;

public class maxSumPartition {
    public static int solve(int i ,int[] nums,int k,int[] dp){
        int n=nums.length;
        if(i==n) return 0;
        if(dp[i]!=-1) return dp[i];
        int ans=Integer.MIN_VALUE;
        int maxElemt=nums[i];
        for(int j=i;j<i+k && j<n;j++){
            maxElemt=Math.max(maxElemt,nums[j]);
            int maxSum=(j-i+1)*maxElemt+solve(j+1, nums,k,dp);
            ans=Math.max(ans,maxSum);
        }
        return dp[i]=ans;
    }
    public static int maxSum(int nums[],int k){
        int n=nums.length;
        int dp[]=new int[n+1];
        // Arrays.fill(dp, -1);
        // int ans=solve(0,nums,k,dp);
        // return ans;
        for(int i=n-1;i>=0;i--){
            int ans=Integer.MIN_VALUE;
            int maxElemt=nums[i];
            for(int j=i;j<i+k && j<n;j++){
                maxElemt=Math.max(maxElemt,nums[j]);
                int maxSum=(j-i+1)*maxElemt+dp[j+1];
                ans=Math.max(ans,maxSum);
            }
            dp[i]=ans;
            
        }
        return dp[0];
    }
    public static void main(String[] args) {
        int nums[]={1,15,7,9,2,5,10};
        System.out.println(maxSum(nums,3));
    }
}
