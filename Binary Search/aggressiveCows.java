import java.util.*;
public class aggressiveCows {
    public static boolean canPlace(int[] stalls,int cows,int minDistance){
        int lastPos=stalls[0];
        int cntCows=0;
        for(int i=1;i<stalls.length;i++){
            if(stalls[i]-lastPos>=minDistance){
                lastPos=stalls[i];
                cntCows++;
            }
            if(cntCows>=cows) return true;
        }
        return false;
    }
    public static int maximumMinimumDistance(int[] stalls,int cows){
        Arrays.sort(stalls);
        int high=stalls[stalls.length-1]-stalls[0];
        int low=1;
        while(low<=high){
            int mid=(low+high)/2;
            if(canPlace(stalls,cows,mid)==true) low=mid+1;
            else high=mid-1;
        }
        return high;
    }
    public static void main(String[] args) {
        int stalls[]={0,3,4,7,10,9};
        System.out.println(maximumMinimumDistance(stalls, 4));
    }
}
