import java.util.*;
public class minimumInRotatedArray {
    public static int minimum(int[] nums){
        int ans=Integer.MAX_VALUE;
        int low=0;
        int high=nums.length-1;
        while(low<=high){
            int mid=(low+high)>>1;
            if(nums[low]<=nums[high]){
                ans=Math.min(nums[low],ans);
                break;
            }
            if(nums[low]<=nums[mid]){
                ans=Math.min(ans,nums[low]);
                low=mid+1;
            }
            else{
                ans=Math.min(ans,nums[mid]);
                high=mid-1;
            }
        }
        return ans;
    }
    
    public static void main(String[] args) {
        
    }
}
