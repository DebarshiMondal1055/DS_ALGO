package GRAPHS;
import java.util.*;
class Tupple{
    int weight;
    int node;
    int parent;
    Tupple(int w,int n,int p){
        weight=w;
        node=n;
        parent=p;
    }
}
class Pair{
    int node;
    int parent;
    Pair(int n,int parent){
        node=n;
        this.parent=parent;
    }
}
public class primsAlgo {
    int minimumSpanningTree(int v,List<List<List<Integer>>> adj){
        PriorityQueue<Tupple> pq=new PriorityQueue<Tupple>((x,y)->x.weight-y.weight);
        pq.add(new Tupple(0,0,-1));
        int vis[]=new int[v];
        int sum=0;
        List<Pair> MST=new LinkedList<>();
        while(!pq.isEmpty()){
            int node=pq.peek().node;
            int wt=pq.peek().weight;
            int parent=pq.peek().parent;
            pq.remove();
            if(parent!=-1 && vis[node]!=1){ //Getting the MST list to get the edges in the MST....
               MST.add(new Pair(parent,node));    
            }
            vis[node]=1;
            sum+=wt;
            for(int i=0;i<adj.get(node).size();i++){
                int adjNode=adj.get(node).get(i).get(0);
                int edgeWt=adj.get(node).get(i).get(1);
                if(vis[adjNode]==0){
                    pq.offer(new Tupple(edgeWt, adjNode, node));
                }
            }
        }
        return sum;
    }
    
    public static void main(String[] args) {
        
    }
}
