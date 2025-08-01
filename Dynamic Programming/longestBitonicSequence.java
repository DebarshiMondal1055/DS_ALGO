import java.util.*;
public class longestBitonicSequence {
    public int longestMountain(int[] arr) {
        int n=arr.length;
        int left[]=new int[n];
        int right[]=new int[n];
        Arrays.fill(left,1);
        Arrays.fill(right,1);
        for(int i=1;i<n;i++){
            if(arr[i-1]<arr[i] && 1+left[i-1]>left[i]){
                left[i]=1+left[i-1];
            }
        }   
        for(int i=n-2;i>=0;i--){
            if(arr[i+1]<arr[i] && 1+right[i+1]>right[i]){
                right[i]=1+right[i+1];
            }
        }
        int maxLen=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(left[i]==1 || right[i]==1)continue;
            maxLen=Math.max(maxLen,left[i]+right[i]-1);
        }
        return (maxLen==Integer.MIN_VALUE)?0:maxLen;
    }
    public static void main(String[] args) {
        int nums[]={1,11,2,10,4,5,2,1};
        System.out.println(longestMountain(nums));
    }
}
