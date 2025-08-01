package Segment_Trees;
import java.util.*;
public class Segment_Tree_Template {
    //Build Segment Tree
    public static void build(int index,int low,int high,int[] nums,int[] seg){
        if(low==high){
            seg[index]=nums[low];
            return;
        }
        int mid=(low+high)/2;
        build(2*index+1,low,mid,nums,seg);
        build(2*index+2, mid+1, high, nums,seg);
        seg[index]=Math.min(seg[2*index+1],seg[2*index+2]);
        return;
    }
    // Process Qeury using Segment Tree/// example : here u took the minimum in the query
    public static int process(int index,int low, int high,int L,int R,int[] seg){
        if(L>high || R<low){
            return Integer.MAX_VALUE;
        }
        if(low>=L && high<=R){
            return seg[index];
        }
        int mid=(low+high)/2;
        int left=process(2*index+1, low, mid, L, R, seg);
        int right=process(2*index+2, mid+1, high, L, R, seg);
        return Math.min(left,right);

    } 
    //Point Update
    public static void update(int index,int low,int high,int i,int val,int[] seg){
        if(low==high){
            seg[index]=val;
            return;
        }
        int mid=(low+high)/2;
        if(i<=mid){
            update(2*index+1,low,mid,i,val,seg);
        }
        else{
            update(2*index+2,mid+1,high,i,val,seg);
        }
        seg[index]=Math.min(seg[2*index+1],seg[2*index+2]);
        return;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] seg=new int[4*n];
        int nums[]=new int[n];
        for(int i=0;i<n;i++) nums[i]=sc.nextInt();
        build(0,0,n-1,nums,seg);
        sc.close();
        
    }
}
