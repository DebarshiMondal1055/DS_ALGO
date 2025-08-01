package GRAPHS;
import java.util.*;

public class detectCycleDfs {
    private static boolean dfs(List<List<Integer>> adj,boolean[] vis,int node,int parent){
       vis[node]=true;
       for(Integer adjNode : adj.get(node)){
        if(!vis[adjNode]){
        if(dfs(adj,vis,adjNode, node)==true) return true;
        }
        else if(parent!=adjNode) return true;
       }
       return false;
    }
    public static boolean isCycle(int v,List<List<Integer>> adj){
        boolean vis[]=new boolean[v+1];
        for(int i=1;i<vis.length;i++){
            if(!vis[i]){
                if(dfs(adj,vis,i,-1))
                return true;
            }
            
        }
        return false;
    }
    public static void main(String[] args) {
    
    }    
}
