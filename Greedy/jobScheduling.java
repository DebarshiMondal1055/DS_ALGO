import java.util.*;
public class jobScheduling {
    public int maxProfit(int[][] jobs){
        Arrays.sort(jobs,(x,y)->Integer.compare(y[2],x[2]));
        int maxDeadline=0;
        for(int it[]: jobs){
            maxDeadline=Math.max(it[1],maxDeadline);
        }
        int hashArray[]=new int[maxDeadline+1];
        Arrays.fill(hashArray, -1);
        int maxProfit=0;
        for(int i=0;i<jobs.length;i++){
            int doneOn=jobs[i][1];
            while(doneOn>=0 && doneOn!=-1){
                doneOn--;
            }
            if(doneOn<0) continue;
            hashArray[doneOn]=jobs[i][0];
            maxProfit+=jobs[i][2];
        }
        return maxProfit;
    }
    public static void main(String[] args) {
        
    }
}
