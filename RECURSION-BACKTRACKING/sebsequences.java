import java.util.*;

public class sebsequences {
    public static List<List<Integer>> ans=new ArrayList<>();
    public static void recursion(int[] nums,List<Integer> list,int index){
        if(index==nums.length){
            ans.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[index]);
        recursion(nums, list,index+1);
        list.removeLast();
        recursion(nums, list,index+1);
    }
    public static List<List<Integer>> findSubsequences(int[] nums){
        
        List<Integer> list=new ArrayList<>();
        recursion(nums,list,0);
        return ans;
    }
    public static void main(String[] args) {
        int arr[]={3,1,2};
        System.out.println(findSubsequences(arr));
    }
}
