import java.util.*;
public class FlipKart {
    public int solve(int i,int j,int[] nums){
        int take=0;
        if(j==-1){
            take=1+solve(i,nums[j],nums);
        }
        if(i==-1){
            take=1+solve(nums[])
        }
    }
    public int maximumLength(int[] nums) {
        int ans=solve(-1,-1,nums);    
    }
    public static void main(String[] args) {
        
    }
}
