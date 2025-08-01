package GRAPHS;
import java.util.*;
public class articulationPoint {
    public int timer=1;
    private void dfs(int node,int parent,int tin[],int low[],boolean vis[],int mark[],List<List<Integer>> adj){
        vis[node]=true;
        tin[node]=timer;
        low[node]=timer;
        int child=0;
        for(int adjNode:adj.get(node)){
            if(adjNode==parent) continue;
            if(!vis[adjNode]){
                dfs(adjNode,node,tin,low,vis,mark,adj);
                low[node]=Math.min(low[node],low[adjNode]);
                if(tin[node]<=low[adjNode] && parent !=-1){
                    mark[node]=1;
                }
                child++;
            }
            else{
                low[node]=Math.min(low[node],tin[adjNode]);
            }
        }
        if(child>1 && parent==-1) mark[node]=1;
    }
    public List<Integer> numOfAriculationPoints(int v,List<List<Integer>> adj){
        int low[]=new int[v];
        int tin[]=new int[v];
        int mark[]=new int[v];
        boolean vis[]=new boolean[v];
        for(int i=0;i<v;i++){
            dfs(i,-1,tin,low,vis,mark,adj);
        }
        List<Integer> points=new LinkedList<>();
        for(int i=0;i<v;i++){
            if(mark[i]==1) points.add(i);
        }
        return points;
    }
    public static void main(String[] args) {
        
    }
}
