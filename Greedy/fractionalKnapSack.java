import java.util.*;
public class fractionalKnapSack {
    public int maxValue(int[][] weights,int capacity){
        Arrays.sort(weights,(x,y)->y[0]/y[1]-x[0]/x[1]);
        int left=capacity;
        int value=0;
        for(int i=0;i<weights.length;i++){
            if(weights[i][1]>=left){
                value+=(weights[i][0]/weights[i][1])*left;
                break;
            }
            else{
                value+=weights[i][0];
                left-=weights[i][1];
            }
        }
        return value;
    }
    public static void main(String[] args) {
        
    }
}
