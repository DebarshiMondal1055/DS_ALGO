import java.util.*;
class Test{
        public static int findTargets(int node,List<List<Integer>> adj,boolean vis[],int k){
        if(k<0) return 0;
        if(k==0) return 1;
        Queue<Integer> q=new LinkedList<>();
        q.offer(node);
        int targets=1;
        while(!q.isEmpty()){
            int n=q.size();
            if(k==0) break;
            for(int i=0;i<n;i++){
                node=q.poll();
                for(int adjNode:adj.get(node)){
                    if(!vis[adjNode]){
                        vis[adjNode]=true;
                        q.offer(adjNode);
                        targets++;
                    }
                }
            }
            k--;
        }
        return targets;
    }
    public static int[] maxTargetNodes(int[][] edges1, int[][] edges2, int k) {
        int n=edges1.length+1;
        int m=edges2.length+1;
        List<List<Integer>> adj1=new ArrayList<>();
        List<List<Integer>> adj2=new ArrayList<>();
        for(int i=0;i<n;i++) adj1.add(new ArrayList<>());
        for(int i=0;i<m;i++) adj2.add(new ArrayList<>());
        for(int i=0;i<edges1.length;i++){
            adj1.get(edges1[i][0]).add(edges1[i][1]);
            adj1.get(edges1[i][1]).add(edges1[i][0]);
        }
        for(int i=0;i<edges2.length;i++){
            adj2.get(edges2[i][0]).add(edges2[i][1]);
            adj2.get(edges2[i][1]).add(edges2[i][0]);
        }
        int maxi=0;
        for(int i=0;i<m;i++){
            boolean vis[]=new boolean[m];
            int noOfTargets=findTargets(i,adj2,vis,k-1);
            maxi=Math.max(maxi,noOfTargets);
        }
        int answer[]=new int[n];
        for(int i=0;i<n;i++){
            boolean vis[]=new boolean[n];
            int noOfTargets=findTargets(i,adj1,vis,k);
            answer[i]=noOfTargets+maxi;
        }
        return answer;
    }
    public static void main(String[] args) {

       int edges1[][]={{0,1},{0,2},{0,3},{0,4}};
        int edges2[][]={{0,1},{1,2},{2,3}};
        int ans[]=maxTargetNodes(edges1,edges2,2);
        for(int it :ans){
            System.out.print(it + " ");
        }
        
    }
}
