import java.util.*;
public class M_ColoringProblem {
    public boolean recursion(int node,List<List<Integer>> adj,int m,int n,int[] color){
        if(node==n) return true;
        for(int i=1;i<=m;i++){
            for(int adjNode: adj.get(node)){
                if(color[adjNode]!=0 && color[adjNode]==i) continue;
                color[node]=i;
                if(recursion(node+1,adj,m,n,color)==true) return true;
                color[node]=0;
            }
        }
        return false;
    }
    public boolean canBeColored(int n,int m,int[][] edges){
        if(m>=n) return true;
        List<List<Integer>> adj=new ArrayList<>();
        int color[]=new int[n];
        for(int i=0;i<n;i++) adj.add(new ArrayList<>());
        for(int[] it:edges){
            adj.get(it[0]).add(it[1]);
            adj.get(it[1]).add(it[0]);
        }
        return recursion(1,adj,m,n,color);
    }
    public static void main(String[] args) {
        
    }
}
