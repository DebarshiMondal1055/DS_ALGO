package GRAPHS;
import java.util.*;
public class eventualSafeNodesBFS {
    public List<Integer> findSafeNodes(int v,List<List<Integer>> adj){
        List<List<Integer>> reverse=new LinkedList<>();
        for(int i=0;i<v;i++){
            reverse.add(new LinkedList<>());
        }
        for(int i=0;i<v;i++){
            for(int it:adj.get(i)){
                reverse.get(it).add(i);
            }
        }
        int[] indegree=new int[v];
        for(int i=0;i<v;i++){
            for(int it:reverse.get(i)){
               indegree[it]++;
            }
        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<v;i++){
            if(indegree[i]==0) q.offer(i);
        }
        List<Integer> safeNodes=new LinkedList<>();
        while(!q.isEmpty()){
            int node=q.poll();
            safeNodes.add(node);
            for(int adjNode:reverse.get(node)){
                indegree[adjNode]--;
                if(indegree[adjNode]==0) q.offer(adjNode);
            }
        }
        return safeNodes;
    }
    public static void main(String[] args) {
        
    }
}
