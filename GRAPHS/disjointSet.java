package GRAPHS;
import java.util.*;
class DisjointSet{
    List<Integer> rank=new LinkedList<>();
    List<Integer> parent=new LinkedList<>();
    List<Integer> size=new LinkedList<>();
    DisjointSet(int n){
        for(int i=0;i<n;i++){ 
            rank.add(0);
            parent.add(i);
            size.add(1);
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

    public void findUnionBySize(int u,int v){
        int pu=findUParent(u);
        int pv=findUParent(v);
        if(pu==pv) return;
        else if(size.get(pu)<size.get(pv)){
            parent.set(pu,pv);
            size.set(pv,size.get(pu)+size.get(pv));
        }
        else{
            parent.set(pv,pu);
            size.set(pu,size.get(pu)+size.get(pv));
        }
    }

}
public class disjointSet {
    
    public static void main(String[] args) {
        DisjointSet ds=new DisjointSet(7);
        ds.findUnionByRank(1, 2);
        ds.findUnionByRank(2, 3);
        ds.findUnionByRank(4, 5); 
        ds.findUnionByRank(6, 7);
        if(ds.findUParent(1)==ds.findUParent(4))
         System.out.println("They belong to the same component");
        
        else 
          System.out.println("They belong to different components");
    }
}
