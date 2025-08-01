import java.util.*;
public class subSets {
    public static List<List<Integer>> findSubSets(int[] nums){
        int n=nums.length;
        int noOfSubSets=1<<n;
        List<List<Integer>> ans=new ArrayList<>();
        for(int i=0;i<noOfSubSets;i++){
            List<Integer> set=new ArrayList<>();
            for(int j=0;j<n;j++){
                if((i & (1<<j))!=0)
                set.add(nums[j]);
            }
            ans.add(set);
        }
        return ans;
    }
    public static void main(String[] args) {
        int nums[]={1,2,3};
        System.out.println(findSubSets(nums));
    }
}
