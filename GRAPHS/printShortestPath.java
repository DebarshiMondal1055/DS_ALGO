package GRAPHS;
import java.util.*;
class Pair{
    int distance;
    int node;
    Pair(int d,int n){
        distance=d;
        node=n;
    }
};
public class printShortestPath {
    public List<Integer> findPath(int v,List<List<List<Integer>>> adj,int src,int dest){
        int dist[]=new int[v];
        int parent[]=new int[v];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[src]=0;
        parent[src]=src;
        PriorityQueue<Pair> pq=new PriorityQueue<Pair>((x,y)->x.distance-y.distance);
        pq.add(new Pair(0,src));
        while(!pq.isEmpty()){
            int distance=pq.peek().distance;
            int node=pq.peek().node;
            pq.remove();
            for(int i=0;i<adj.get(node).size();i++){
                   int weight=adj.get(node).get(i).get(1);
                   int adjNode=adj.get(node).get(i).get(0);
                   if(distance+weight<dist[adjNode]){
                       dist[adjNode]=distance+weight; 
                       pq.offer(new Pair(weight+distance,adjNode));
                       parent[adjNode]=node;
                   }
            }
        }
        
        List<Integer> ans=new LinkedList<>();
        int node=dest;
        while(parent[node]!=1){
            ans.addFirst(parent[node]);
            node=parent[node];
        }
        return ans;
    }
    public static void main(String[] args) {
        
    }
}
