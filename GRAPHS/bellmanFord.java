package GRAPHS;
import java.util.*;
public class bellmanFord {
    int[] shortesParth(List<List<Integer>> edges,int s,int n){
        int[] dist=new int[n];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[s]=0;
        for(int i=0;i<n-1;i++){
            for(List<Integer> it : edges){
                int u=it.get(0);
                int v=it.get(1);
                int wt=it.get(2);
                if(dist[u]!=Integer.MAX_VALUE && dist[u]+wt<dist[v]){
                    dist[v]=dist[u]+wt;
                }
            }
        }
        return dist;
    }
    public static void main(String[] args) {
        
    }
}
