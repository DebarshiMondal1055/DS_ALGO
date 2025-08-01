package Arrays_Striver;
import java.util.*;

public class maxSubarraySumEqualsK {
    public static int maximumLength(int[] nums,int k){
        int n=nums.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        int sum=0;
        int maxLen=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            if(sum==k) maxLen=Math.max(maxLen,i+1);
            int rem=sum-k;
            if(map.containsKey(rem)){
                maxLen=Math.max(maxLen,i-map.get(rem));
            }
            if(!map.containsKey(sum)) map.put(sum,i);
        }
        return maxLen;
    }
    public static void main(String[] args) {
        int[] nums={1,2,3,1,1,1,1,4,2,4};
        System.out.println(maximumLength(nums, 3));
    }
}
