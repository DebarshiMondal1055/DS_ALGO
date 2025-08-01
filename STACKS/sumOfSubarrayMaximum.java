import java.util.*;
public class sumOfSubarrayMaximum {
    public static int[] findNGI(int[] arr){
        Stack<Integer> st=new Stack<>();
        int ans[]=new int[arr.length];
        for(int i=arr.length-1;i>=0;i--){
            while(!st.empty() && arr[i]>arr[st.peek()]){
                st.pop();
            }
            if(st.isEmpty()){
                ans[i]=arr.length;
                st.push(i);
            }
            else{
                ans[i]=st.peek();
                st.push(i);
            }
        }
        return ans;
    }
    public static int[] findPGI(int[] arr){
        Stack<Integer> st=new Stack<>();
        int ans[]=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            while(!st.empty() && arr[i]>arr[st.peek()]){
                st.pop();
            }
            if(st.isEmpty()){
                ans[i]=-1;
                st.push(i);
            }
            else{
                ans[i]=st.peek();
                st.push(i);
            }
        }
        return ans;
    }
    public static void main(String[] args) {
       int total=0;
       int nums[]={1,4,3,2};
       int[] ngi=findNGI(nums);
       int[] pgi=findNGI(nums);
       for(int i=0;i<nums.length;i++){
        int right=ngi[i]-i;
        int left=i-pgi[i];
        total=total+(left*right*nums[i]);
       }
       System.out.println(total);   
    }
}
