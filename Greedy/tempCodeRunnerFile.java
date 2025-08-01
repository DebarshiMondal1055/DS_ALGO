class Pair{
    int node;
    int weight;
    Pair(int n,int w){
        node=n;
        weight=w;
    }
}
public class leetcode {
    public static void dfs(int node,List<List<Pair>> adj, boolean[] vis){
        vis[node]=true;
        for(Pair adjNode:adj.get(node)){
            if(!vis[adjNode.node]){
                dfs(adjNode.node,adj,vis);
            }
        }
        return;
    }
    public static int cost(int node,List<List<Pair>> adj,boolean[] vis){
        vis[node]=true;
        int maxi=Integer.MIN_VALUE;
        for(Pair adjNode:adj.get(node)){
            if(!vis[adjNode.node]){
                int maxCost=cost(adjNode.node,adj,vis);
                maxi=Math.max(maxi,Math.max(maxCost,adjNode.weight));
            }
        }
        return maxi;
    }
    public static int findComponents(int n,List<List<Pair>> adj){
        boolean vis[]=new boolean[n];
        int count=0;
        for(int i=0;i<n;i++){
            if(!vis[i]){
                count++;
                dfs(i,adj,vis);
            }
        }
        return count;
    }
    public static int minCost(int n, int[][] edges, int k) {

        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        List<List<Pair>> ans=new ArrayList<>();
        for(int it[]:edges){
            pq.offer((it[2]));
        }
        if(k==1) return pq.peek();
        boolean removed[]=new boolean[edges.length];
        while(!pq.isEmpty()){
            int maxWeight=pq.poll();
            List<List<Pair>> adj=new ArrayList<>();
            for(int i=0;i<n;i++){
                adj.add(new ArrayList<>());
            }
            for(int i=0;i<edges.length;i++){
                if(edges[i][2]==maxWeight && !removed[i]){
                    removed[i]=true;
                    continue;
                
                }
                adj.get(edges[i][0]).add(new Pair(edges[i][1],edges[i][2]));
                adj.get(edges[i][1]).add(new Pair(edges[i][0],edges[i][2]));
            
            }

            int count=findComponents(n,adj);
            if(count>k){
               break;
            }
            else{
                ans=new ArrayList<>(adj);
            }
        }
        int minCost=Integer.MAX_VALUE;
        boolean vis[]=new boolean[n];
        for(int i=0;i<n;i++){
            if(!vis[i]){
                minCost=Math.min(minCost,cost(i,ans,vis));
            }
        }
        return minCost;
    }