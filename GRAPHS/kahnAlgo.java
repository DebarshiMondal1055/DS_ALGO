package GRAPHS;
import java.util.*;
public class kahnAlgo {
    public List<Integer> topoSort(int v,List<List<Integer>>adj){
        int indegree[]=new int[v];
        List<Integer> list=new LinkedList<>(); 
        for(int i=0;i<v;i++){
            for(int it:adj.get(i)){
                indegree[it]++;
            }
        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<v;i++){
            if(indegree[i]==0) q.offer(i);
        }
        while(!q.isEmpty()){
            int node=q.poll();
            list.add(node);
            for(int adjNode: adj.get(node)){
                indegree[adjNode]--;
                if(indegree[adjNode]==0){
                    q.offer(adjNode);
                    
                }
            }
        }
        return list;
    }
    public static void main(String[] args) {
        
    }
}
