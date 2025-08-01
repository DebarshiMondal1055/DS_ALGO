package GRAPHS;
import java.util.*;
class DisjointSet{
    List<Integer> rank=new LinkedList<>();
    List<Integer> parent=new LinkedList<>();
    DisjointSet(int n){
        for(int i=0;i<n;i++){
            rank.add(0);
            parent.add(i);
        }
    }
    public int findUParent(int node){
        if(parent.get(node)==node) return node;
        int ulp=findUParent(parent.get(node));
        parent.set(node,ulp);
        return parent.get(node); 
    }
   
    public void findUnionByRank(int u,int v){
        int pu=findUParent(u);
        int pv=findUParent(v);
        if(pu==pv) return;
        else if(rank.get(pu)<rank.get(pv)){
            parent.set(pu,pv);
        }
        else if(rank.get(pu)>rank.get(pv)){
            parent.set(pv,pu);
        }
        else{
            parent.set(pv,pu);
            rank.set(pu,rank.get(pv));
        }
    }

};
class Edge implements Comparable<Edge>{
    int src,dest,wt;
    Edge(int s,int d,int w){
        src=s;
        dest=d;
        wt=w;
    }
    public int compareTo(Edge comparebleEdge){
        return this.wt-comparebleEdge.wt;
    }
};
public class kruskalsAlgo {
    public int minimumWeight(int v,List<List<List<Integer>>> adj){
        List<Edge> edges=new LinkedList<Edge>();
        for(int i=0;i<adj.size();i++){
            for(int j=0;j<adj.get(i).size();i++){
                int adjNode=adj.get(i).get(j).get(0);
                int edWt=adj.get(i).get(j).get(1);
                Edge temp=new Edge(i, adjNode, edWt);
                edges.add(temp);
            }
        }
        DisjointSet ds=new DisjointSet(v);
        Collection.sort(edges);
        int wtMST=0;     
        for(int i=0;i<edges.size();i++){
            int edWt=edges.get(i).wt;
            int adjNode=edges.get(i).dest;
            int node=edges.get(i).src;
            if(ds.findUParent(node)!=ds.findUParent(adjNode)){
                wtMST+=edWt;
                ds.findUnionByRank(node, adjNode);
            }
            
        }
    }
    
    public static void main(String[] args) {
        
     }
}
