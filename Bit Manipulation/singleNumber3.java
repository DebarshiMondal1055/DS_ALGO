import java.util.*;
public class singleNumber3 {
    public int[] findUniqueNumbers(int[] nums){
        int xor=0;
        for(int i=0;i<nums.length;i++){
            xor=xor^nums[i];
        }
        int firstDiffBit=(xor&(xor-1))^xor;
        int bucket1=0;
        int bucket2=0;
        for(int i=0;i<nums.length;i++){
            if((nums[i]&firstDiffBit)==0) bucket1=bucket1^nums[i]; 
            else bucket2=bucket2^nums[i];
        }
        int ans[]=new int[2];
        ans[0]=bucket1;
        ans[1]=bucket2;
        return ans;
    }
    public static void main(String[] args) {
        
    }
}
