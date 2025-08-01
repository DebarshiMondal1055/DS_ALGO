package GRAPHS;
import java.util.*;
public class shortestPathUG {
    public int[] shortestPaths(int v,List<List<Integer>> adj,int src){
        int[] dist=new int[v];
        Arrays.fill(dist,-1);
        Queue<Pair> q=new LinkedList<>();
        q.offer(new Pair(src,0));
        while(!q.isEmpty()){
            Pair p=q.poll();
            int node=p.val;
            int u=p.parent;
            for(int adjNode:adj.get(node)){
                if(1+u<dist[adjNode]){
                    dist[adjNode]=1+u;
                    q.offer(new Pair(adjNode,dist[adjNode]));
                }
            }
        }
        return dist;
    }
    public static void main(String[] args) {
        
    }
}
