public class partitionSumMinDifference {
    public static int minDifference(int[] nums){
        int n=nums.length;
        int target=0;
        for(int it:nums) target+=it;
        boolean[][] dp=new boolean[n][target+1];

        for(int i=0;i<n;i++){
            dp[i][0]=true;
        }
        dp[0][nums[0]]=true;
        for(int i=1;i<n;i++){
            for(int j=1;j<=target;j++){
                boolean take=(nums[i]<=j)?dp[i-1][j-nums[i]]:false;
                dp[i][j]=dp[i-1][j]|| take;
            }
        }
        int minDiff=Integer.MAX_VALUE;
        for(int j=0;j<=target;j++){
            if(dp[n-1][j]==true){
                minDiff=Math.min(minDiff,Math.abs(2*j-target));                
            }
        }
        return minDiff;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4};
        System.out.println(minDifference(arr));
    }
}
