import java.util.*;
class Pair{
    int node;
    int time;
    Pair(int n,int t){
        node=n;
        time=t;
    }
}
public  class NMeetingsInARoom {
    public static int minTime(int n, int[][] edges) {
        int m=edges.length;
        List<List<List<Integer>>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int start = edge[2];
            int end = edge[3];
            adj.get(u).add(Arrays.asList(v, start, end));
        }
        int dist[]=new int[n];
        Arrays.fill(dist,Integer.MAX_VALUE);
        PriorityQueue<Pair> pq=new PriorityQueue<>((x,y)->x.time-y.time);
        pq.offer(new Pair(0, 0));
        while(!pq.isEmpty()){
            int node=pq.peek().node;
            int time=pq.peek().time;
            pq.remove();
            for(List<Integer> adjNode:adj.get(node)){
                int next=adjNode.get(0);
                int start=adjNode.get(0);
                if(1+start-time<dist[next]){
                    dist[next]=1+start-time;
                    pq.offer(new Pair(next,dist[next]));
                }
            }
        }
        return dist[n-1];
    }
    public static void main(String[] args) {
        int nodes[][]={{0,1,0,1},{1,2,2,5}};
        System.out.println(minTime(3, nodes));
    }
}
