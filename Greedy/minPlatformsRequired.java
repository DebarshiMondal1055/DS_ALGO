import java.util.*;
public class minPlatformsRequired {
    public int maxCandies(int[] status, int[] candies, int[][] keys, int[][] containedBoxes, int[] initialBoxes) {
        int n=status.length;
        boolean opened[]=new boolean[n];
        HashSet<Integer> remBoxes=new HashSet<>();
        Queue<Integer> q=new LinkedList<>();
        for(int it:initialBoxes){
            if(status[it]==1){
                q.offer(it);
                opened[it]=true;
            }
            else remBoxes.add(it); 
        }
        int count=0;
        while(!q.isEmpty()){
            int box=q.poll();
            count+=candies[box];
            for(int key: keys[box]){
                status[key]=1;
                if(remBoxes.contains(key) && !opened[key]){
                    q.offer(key);
                    remBoxes.remove(key);
                    opened[key]=true;
                }
            }
            for(int contain:containedBoxes[box]){
                if(status[contain]==1 && !opened[contain]){
                     q.offer(contain);
                     opened[contain]=true;
                }
                else remBoxes.add(contain);
            }
        }
        return count;
    }
    public static void main(String[] args) {
        
    }    
}
