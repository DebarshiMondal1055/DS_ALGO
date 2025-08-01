import java.util.*;
public class numberOfTimesRotated {
    public static int numberOfRotations(int[] nums){
        int ans=Integer.MAX_VALUE;
        int low=0;
        int high=nums.length-1;
        int index=-1;
        while(low<=high){
            int mid=(low+high)>>1;
            if(nums[low]<=nums[high]){
                ans=Math.min(nums[low],ans);
                index=low;
                break;
            }
            if(nums[low]<=nums[mid]){
                if(nums[low]<ans){
                    ans=nums[low];
                    index=low;
                }
                low=mid+1;
            }
            else{
                if(nums[mid]<ans){
                    ans=nums[mid];
                    index=mid;
                }
                high=mid-1;
            }
        }
        return index;
    }
    public static void main(String[] args) {
        int nums[]={3,4,5,1,2};
        System.out.println(numberOfRotations(nums));
    }
}
