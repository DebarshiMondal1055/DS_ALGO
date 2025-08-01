import static java.lang.Math.*;
import java.util.*;
import java.util.Arrays;
public class KnapSack {
    public static  int solve(int index,int[] weight,int[] value,int capacity,int[][] dp){
        int n=weight.length;
        if(index==n) return 0;
        if(capacity<=0) return 0;
        if(dp[index][capacity]!=-1) return dp[index][capacity];
        int take=(weight[index]<=capacity)?value[index]+solve(index+1,weight,value,capacity-weight[index],dp):0;
        int notTake=0+solve(index+1,weight,value,capacity,dp);
        return max(take,notTake);
    }
    public static int maxValue(int[] weight,int[] value,int capacity){
        int n=weight.length;
        int[][] dp=new int[n][capacity+1];
        // for(int it[]:dp){
        //     Arrays.fill(it,-1);
        // }
        // int ans=solve(0,weight,value,capacity,dp);
        // return ans;
        for(int i=0;i<n;i++){
            dp[i][0]=0;
        }
        for(int j=1;j<=capacity;j++){
            if(weight[0]<=j)dp[0][j]=value[0];
        }
        for(int i=1;i<n;i++){
            for(int j=1;j<=capacity;j++){
                int take=(weight[i]<=j)?dp[i-1][j-weight[i]]+value[i]:0;
                dp[i][j]=max(dp[i-1][j],take);
            }
        }
        return dp[n-1][capacity];
    }    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int wt[]=new int[n];
        int val[]=new int[n];
        for(int i=0;i<n;i++){
            wt[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            val[i]=sc.nextInt();
        }
        System.out.println(maxValue(wt, val, 8));        
    }
}
