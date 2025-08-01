package GRAPHS;
import java.util.*;
class Pair{
    int val;
    int parent;
    Pair(int val,int parent){
        this.val=val;
        this.parent=parent;
    }
}
public class detectCycle {
    public static boolean bfs(List<List<Integer>> adj,boolean[] vis,int src){
        vis[src]=true;
        Queue<Pair> q=new LinkedList<>();
        q.offer(new Pair(src,-1));
        while(!q.isEmpty()){
            int node=q.peek().val;
            int parent=q.peek().parent;
            q.remove();
            for(Integer adjNode : adj.get(node)){
                if(!vis[adjNode]){
                    q.offer(new Pair(adjNode,node));
                    vis[adjNode]=true;

                }
                else if(parent!=adjNode){
                    return true;
                }
            }
        }
        return false;

    }
    public  static  boolean isCycle(int v,List<List<Integer>> adj){
        for(int i=0;i<=v;i++){
            boolean[] vis=new boolean[v+1];
            if(bfs(adj,vis,i))
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        
    }
}
