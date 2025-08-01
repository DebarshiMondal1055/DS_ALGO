package GRAPHS;
import java.util.*;
public class shortestPathInDAG {
    public void topoSort(int node,boolean[] vis,List<List<Pair>> adj,Stack<Integer> st){
        vis[node]=true;
        for(Pair adjNode:adj.get(node)){
            if(!vis[adjNode.val]){
                topoSort(adjNode.val, vis, adj, st);
            }
        }
        st.push(node);
        return;
    }
    public int[] shortestPath(int n,int m,int[][] edges){
        List<List<Pair>> adj=new LinkedList<>();
        for(int i=0;i<n;i++){
            adj.add(new LinkedList<Pair>());
        }
        for(int i=0;i<m;i++){
            adj.get(edges[i][0]).add(new Pair(edges[i][1],edges[i][2]));
        }
        Stack<Integer> st=new Stack<>();
        boolean vis[]=new boolean[n];
        for(int i=0;i<n;i++){
            if(!vis[i]){
                topoSort(i,vis,adj,st);
            }
        }
        int[] dist=new int[n];
        Arrays.fill(dist,(int)(1e9));
        dist[st.peek()]=0;
        while(!st.isEmpty()){
            int node=st.peek();
            st.pop();
            for(Pair adjNode:adj.get(node)){
                dist[adjNode.val]=Math.min(dist[adjNode.val],dist[node]+adjNode.parent);
            }

        }
        return dist;
    }
    public static void main(String[] args) {
        
    }
}
