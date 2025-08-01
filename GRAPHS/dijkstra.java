package GRAPHS;
import java.util.*;
class Pair{
    int node;
    int distance;
    Pair(int n,int d){
        node=n;
        distance=d;
    }
};
public class dijkstra {
    int[] findShortestPaths(int v,List<List<List<Integer>>> adj,int s){
        int[] dist=new int[v];
        PriorityQueue<Pair> pq=new PriorityQueue<Pair>((x,y)->x.distance-y.distance);
        Arrays.fill(dist,(int)1e9);
        dist[s]=0;
        pq.add(new Pair(0,s));
        while(pq.size()!=0){
            int distance=pq.peek().distance;
            int node=pq.peek().node;
            pq.remove();
            for(int i=0;i<adj.get(node).size();i++){
                int weight=adj.get(node).get(i).get(1);
                int adjNode=adj.get(node).get(i).get(0);
                if(distance+weight<dist[adjNode]){
                    dist[adjNode]=distance+weight;
                    pq.add(new Pair(dist[adjNode],node));
                }
            }
        }
        return dist;
    }
    public static void main(String[] args) {
        
    }
}
