import java.util.*;
public class GFG {
    public static long factorial(int n){
        if(n==1 || n==0) return 1;
        return n*factorial(n-1);
    }
    public static boolean isDivisible(int x,long factN,int k){
        if(factN%(long)Math.pow(k,x)==0) return true;
        else return false;
        
    }
    public  static int maxKPower(int n, int k) {
        long factN=factorial(n);
        if(factN%k!=0) return 0;
        int low=1;
        int high=(int)((long)Math.log(factN)/(long)Math.log(k));
        System.out.println(high);
        while(low<=high){
            int mid=low+(high-low)/2;
            if(isDivisible(mid,factN,k))low=mid+1;
            else high=mid-1;
        }
        return high;
        
    }
    public static void main(String[] args) {
        System.out.println(maxKPower(21, 7));
    }
}
