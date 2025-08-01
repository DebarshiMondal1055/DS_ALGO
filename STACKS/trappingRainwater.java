import java.util.*;
public class trappingRainwater {
    public static int totalUnits(int[] levels){
        int left=0;
        int lmax=0;
        int rmax=0;
        int right=levels.length-1;
        int total=0;
        while(left<right){
            if(levels[left]<levels[right]){
                if(levels[left]<lmax){
                   total+=lmax-levels[left];
                }
                else{
                    lmax=levels[left];
                }
                left++;
            }
            else{
                if(rmax>levels[right]){
                    total+=rmax=levels[right];
                }
                else{
                    rmax=levels[right];
                }
                right--;
            }
        }
        return total;
    }   
    public static void main(String[] args) {
        int a[]={0,1,0,2,1,0,1,3,2,1,2,1};
        int ans=totalUnits(a);
        System.out.println(ans);
    }
}
