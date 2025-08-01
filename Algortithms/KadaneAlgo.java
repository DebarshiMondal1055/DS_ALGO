import java.util.ArrayList;

public class KadaneAlgo {
    public static ArrayList<int[]> ans=new ArrayList<>();
    public static long maxSum(int[] nums){
        int n=nums.length;
        long maxi=Long.MIN_VALUE;
        long sum=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            maxi=Math.max(maxi,sum);
            if(sum<0) sum=0;
        }
        return maxi;
    }
    //for printing the subarray

    public static ArrayList<int[]> printMaxSubArray(int[] nums){
        int n=nums.length;
        long maxi=Long.MIN_VALUE;
        long sum=0;
        int left=-1,right=-1;
        for(int i=0;i<n;i++){
            if(sum==0) left=i;
            sum+=nums[i];
            if(sum>maxi){
                right=i;
                maxi=sum;
                ans.add(new int[]{left,right});
            }
            if(sum<0) sum=0;
        }
        return ans;
    }
    
    public static void main(String[] args) {
        int nums[]={-2,-3,-4,-1,-2,-1,-5,-3};
        System.out.println(printMaxSubArray(nums));
    }
}
