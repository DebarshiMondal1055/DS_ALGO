import java.util.Arrays;

public class houseRobberIV {
        public static boolean canRob(int[] nums,int k,int capability){
        int prev=-2;
        int countHouses=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<=capability && i-prev>1){
                countHouses++;
                prev=i;
            }
        }
        System.out.println(countHouses);
        return (countHouses>=k)?true:false;
    }
    public static int minCapability(int[] nums, int k) {
       int[] houses=new int[nums.length];
       for(int i=0;i<nums.length;i++){
        houses[i]=nums[i];
       } 
       Arrays.sort(houses);
       int low=0;
       int high=nums.length-1;
       while(low<=high){
            int mid=low+(high-low)/2;
            if(canRob(nums,k,houses[mid])) high=mid-1;
            else low=mid+1;
       }
       return houses[low];
    }
    public static void main(String[] args) {
        int[] nums={2,7,9,3,1};
        System.out.println(minCapability(nums, 2));   
    }
}
