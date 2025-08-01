import java.util.*;

public class subsetsSum {
    public static List<Integer> ans=new ArrayList<>();
    public static int sum=0;
    public static void recursion(int[] nums,int index){
        if(index==nums.length){
            ans.add(sum);
            return;
        }
        sum+=nums[index];
        recursion(nums, index+1);
        sum-=nums[index];
        recursion(nums, index+1);
    }
    public static List<Integer> findSum(int[] nums){ 
            recursion(nums,0);
            return ans;
    }
    public static void main(String[] args) {
        int arr[]={2,3};
        System.out.println(findSum(arr));
    }
}
