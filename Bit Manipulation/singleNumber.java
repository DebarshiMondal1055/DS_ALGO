import java.util.*;
public class singleNumber {
    public static int findSingleNumber(int[] nums){
        int ones=0;
        int twoes=0;
        for(int i=0;i<nums.length;i++){
            ones=(ones^nums[i])&(~twoes);
            twoes=(twoes^nums[i])&(~ones);
        }
        return ones;
    }
    public static void main(String[] args) {
        int arr[]={2,2,3,2};
        System.out.println(findSingleNumber(arr));
    }
}
