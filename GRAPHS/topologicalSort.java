package GRAPHS;
import java.util.*;
public class topologicalSort {
    private void dfs(int node,boolean[] vis,List<List<Integer>> adj,Stack<Integer> st){
        vis[node]=true;
        for(int adjNode: adj.get(node)){
            if(!vis[adjNode]){
                dfs(adjNode,vis,adj,st);
            }
        }
        st.push(node);
        return;
    }
    public List<Integer> topoSort(int v,List<List<Integer>> adj){
        boolean[] vis=new boolean[v];
        Stack<Integer> st=new Stack<>();
        List<Integer> list=new LinkedList<>();
        for(int i=0;i<v;i++){
            if(!vis[i]){
                dfs(i,vis,adj,st);
            }
        }
        while(!st.isEmpty()){
            list.add(st.peek());
            st.pop();
        }
        return list;
    }
    public static void main(String[] args) {
        
    }
}
