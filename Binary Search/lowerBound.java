import java.util.*;
public class lowerBound {
    public int findLowerBound(int[] nums,int target,int si){
        int low=si;
        int high=nums.length-1;
        int ans=nums.length;
        while(low<=high){
            int mid=(high+low)/2;
            if(nums[mid]>=target){
                ans=mid;
                high=mid-1;
            }
            else low=mid+1;
        }
        return ans;

    }
    public int findUpperBound(int[] nums,int target){
        int low=0;
        int high=nums.length-1;
        while(low<=high){
            int mid=(high+low)/2;
            if(nums[mid]>=target){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return (high>=0)?nums[high]:-1;
    }
    public int findFloorValue(int[] nums,int target,int si){
        int low=si;
        int high=nums.length-1;
        int ans=nums.length;
        while(low<=high){
            int mid=(high+low)>>1;
            if(nums[mid]<=target){
                ans=mid;
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
       int arr[]={1,3,4};
       lowerBound ob=new lowerBound();
       System.out.println(ob.findLowerBound(arr, 8,0));
       System.out.println(ob.findUpperBound(arr, 2));  
       
    }
}
