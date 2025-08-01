package GRAPHS;
import java.util.*;
public class kosaraju {
    private void DFS(int node,List<List<Integer>> adj,boolean[] vis,Stack<Integer> st){
        vis[node]=true;
        for(int adjNode:adj.get(node)){
            if(!vis[adjNode]) DFS(adjNode,adj,vis,st);
        }
        st.push(node);
    }
    private void reverseGraph(int v,List<List<Integer>> adj,List<List<Integer>> rev){
        for(int i=0;i<adj.size();i++){
            if(adj.get(i).size()==0) continue;
            for(int adjNode:adj.get(i)){
                rev.get(adjNode).add(i);
            }
        }
    }
    private void dfs(int node,List<List<Integer>> adj,boolean[] vis){
        vis[node]=true;
        for(int adjNode:adj.get(node)){
            if(!vis[adjNode]) dfs(adjNode,adj,vis);
        }
    }
    public int findSCC(int v,List<List<Integer>> adj){
        boolean vis[]=new boolean[v];
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<v;i++){
            DFS(i,adj,vis,st);
        }
        List<List<Integer>> revList=new LinkedList<>();
        for(int i=0;i<v;i++){
            revList.add(new LinkedList<Integer>());
        }
        reverseGraph(v,adj,revList);
        Arrays.fill(vis,false);
        int count=0;
        while(!st.isEmpty()){
            int node=st.peek();
            st.pop();
            if(!vis[node]){
                count++;
                dfs(node,revList,vis);
            }
        }
        return count;
    }
    public static void main(String[] args) {
        
    }
}
