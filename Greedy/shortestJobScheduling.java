import java.util.*;
class shortestJobScheduling{
    public int shortestAvg(int jobs[]){
        Arrays.sort(jobs);
        int[] schedule=new int[jobs.length];
        for(int i=1;i<jobs.length;i++){
            schedule[i]=schedule[i-1]+jobs[i-1];
        }
        int sum=0;
        for(int it: schedule){
            sum+=it;
        }
        return sum/jobs.length;
    }
    public static void main(String[] args) {
        
    }
}