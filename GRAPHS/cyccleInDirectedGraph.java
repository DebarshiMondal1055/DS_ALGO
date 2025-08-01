package GRAPHS;
import java.util.*;
public class cyccleInDirectedGraph {
    public boolean dfs(int node,boolean[] vis,List<List<Integer>> adj,int[] parent){
        vis[node]=true;
        for(Integer it:adj.get(node)){
            if(!vis[it]){
                parent[it]=node;
                if(dfs(it,vis,adj,parent)) return true;
            }
            if(parent[it]!=node && parent[it]==-1) 
            return true;
        }
        return false;
    }
    public boolean detectCycle(int v,List<List<Integer>> adj){
        boolean[] vis=new boolean[v+1];
        int[] parent=new int[v+1];
        parent[1]=-1;
        for(int i=1;i<v+1;i++){
            if(vis[i]==false){
                if(dfs(i,vis,adj,parent)) return true;
            }
        }
        return false;
    } 
    public static void main(String[] args) {
        
    }
}
