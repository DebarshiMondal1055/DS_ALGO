package GRAPHS;
import java.util.*;
public class eventualSafeStates {
    public boolean dfs(int node,List<List<Integer>> adj,boolean[] vis,int[] path,int[] check){
        vis[node]=true;
        path[node]=1;
        check[node]=0;
        for(Integer adjNode: adj.get(node)){
            if(!vis[adjNode]){
                if(dfs(adjNode,adj,vis,path,check)){
                    path[node]=0;
                    return true;
                }
            }
            else if(path[adjNode]==path[node]){
                path[node]=0;
                return true;

            } 

        }
        check[node]=1;
        path[node]=0;
        return false;
    }
    public List<Integer> findSafeStates(int v,List<List<Integer>> adj){
        boolean[] vis=new boolean[v];
        int[] path=new int[v];
        int[] check=new int[v];
        List<Integer> safeNodes=new LinkedList<>();
        for(int i=0;i<v;i++){
            if(!vis[i]){
                dfs(i,adj,vis,path,check);
            }
        }
        for(int i=0;i<v;i++){
            if(check[i]==1) safeNodes.add(i);
        }
        return safeNodes;
    }
    public static void main(String[] args) {
        
    }
}
