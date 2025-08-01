import java.util.*;
public class nearestSmallerElement {
    public static int[] smallerElements(int[] nums){
        int ans[]=new int[nums.length];
        Stack <Integer> st=new Stack<>();
        for(int i=0;i<nums.length;i++){
            while(!st.empty() && st.peek()>nums[i]){
                st.pop();
            }
            if(st.empty()){
                ans[i]=-1;
                st.push(nums[i]);
            }
            ans[i]=st.peek();
            st.push(nums[i]);
        }
        return ans;
    }
    public static void main(String[] args) {
        int a[]={4,6,2,10,18}; 
        int ans[]=smallerElements(a);
        for(int i=0;i<a.length;i++){
            System.out.println(ans[i]+" ");
        }

    }
}
