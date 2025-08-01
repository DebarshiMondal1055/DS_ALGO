import java.util.Arrays;

public class subsetSumEqualToK {
    public static boolean solve(int index,int nums[],int target,int[][] dp){
        if(target==0) return true;
        if(target<0) return false;
        if(index==nums.length-1){
            if(target==nums[index]) return true;
            else return false;
        }
        if(dp[index][target]!=-1) return dp[index][target]==1;
        boolean ans= solve(index+1,nums,target-nums[index],dp) || solve(index+1,nums,target,dp);
        dp[index][target]= (ans)?1:0;
        return (dp[index][target]==1)?true:false;
    }
    public static  boolean sumExists(int[] arr,int k){
        int n=arr.length;
        boolean[][] dp=new boolean[n][k+1];
        // for(int[] it: dp){
        //     Arrays.fill(it,-1);
        // }
        // boolean ans=solve(0,arr,k,dp);
        // return ans;

        for(int i=0;i<n;i++){
            dp[i][0]=true;
        }
        dp[0][arr[0]]=true;
        for(int i=1;i<n;i++){
            for(int j=1;j<=k;j++){
                boolean take=(arr[i]<=j)?dp[i-1][j-arr[i]]:false;
                dp[i][j]=dp[i-1][j]|| take;
            }
        }
        return dp[n-1][k];
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4};
        System.out.println(sumExists(arr, 4));
    }
}
