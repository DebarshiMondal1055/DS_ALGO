import java.util.*;
public class nextGreaterElement {
    public static int[] nextGreater(int[] nums){
        Stack<Integer> st=new Stack<>();
        int nge[]=new int[nums.length];
        nge[nums.length-1]=-1;
        st.push(nums.length-1);
        for(int i=nums.length-2;i>=0;i--){
            if(nums[i]<st.peek()){
                    nge[i]=st.peek();
                    st.push(nums[i]);
            }
            else{
                while(st.empty()==false && nums[i]>st.peek()){
                    st.pop();                  
                }
                if(st.empty()){
                    nge[i]=-1;
                    st.push(nums[i]);
                    continue;
                }
                else{
                nge[i]=st.peek();
                st.push(nums[i]);
                }
            }
            
        }
        return nge;
    }
    public static void main(String[] args) {
        int a[]={6,0,8,1,3};
        int ans[]=nextGreater(a);
        for(int i=0;i<ans.length;i++){
            System.out.print(ans[i]+" ");
        }
    }
}
