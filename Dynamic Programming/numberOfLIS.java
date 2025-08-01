import java.util.*;
public class numberOfLIS {
    public static int findNumberOfLIS(int[] nums) {
        int  n=nums.length;
        int dp[]=new int[n];
        int count[]=new int[n];
        Arrays.fill(dp,1);
        Arrays.fill(count,1);
        int maxLen=1;
        for(int i=1;i<n;i++){
            for(int j=i-1;j>=0;j--){
                if(nums[j]<nums[i] && 1+dp[j]>dp[i]){
                    dp[i]=1+dp[j];
                    count[i]=1;
                }
                else if(nums[j]<nums[i] && 1+dp[j]==dp[i]){
                    count[i]+=count[j];
                }
            }
            maxLen=Math.max(maxLen,dp[i]);
        }
        int ans=0;
        for(int i=0;i<n;i++){
            if(dp[i]==maxLen){
                ans+=count[i];
            }
        }
        return ans;
    }    
    public static void main(String[] args) {
        int[] nums={1,3,5,4,7};
        System.out.println(findNumberOfLIS(nums));
    }
}
