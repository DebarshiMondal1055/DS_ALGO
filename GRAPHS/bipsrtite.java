package GRAPHS;
import java.util.*;
public class bipsrtite {
    public static boolean isBipartite(int v,List<List<Integer>> adj){
        int vis[]=new int[v+1];
        Queue<Integer> q=new LinkedList<>();
        q.offer(1);
        vis[1]=1;
        while(!q.isEmpty()){
            int node=q.poll();
            for(Integer it: adj.get(node)){
                if(vis[it]==0){
                    q.offer(it);
                    if(vis[node]==1)
                    vis[it]=2;
                    else
                    vis[it]=1;
                }
                else if(vis[it]==vis[node])
                return false;
            }
        }
        return true;
    } 
    public static void main(String[] args) {
        
    }
}
