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

};
public class stonesRemoval {
    public int maxStonesRemoved(int[][] stones,int n){
        int maxRow=0;
        int maxCol=0;
        for(int i=0;i<stones.length;i++){
             maxRow=Math.max(maxRow,stones[i][0]);
             maxCol=Math.max(maxCol,stones[i][1]);
        }

        int grid[][]=new int[maxRow][maxCol];
        for(int i=0;i<grid.length;i++){
             grid[stones[i][0]][stones[i][1]]=1;
        }
        DisjointSet ds=new DisjointSet(maxRow+maxCol);

        for(int i=0;i<=maxRow;i++){
            for(int j=0;j<=maxCol;j++){
                if(stones[i][j]==1){
                    ds.findUnionBySize(i, j+maxRow+1);
                }
            }
        }
        HashSet<Integer> st=new HashSet<>();
        for(int i=0;i<=maxRow+maxCol+1;i++){
            int parent=ds.findUParent(i);
            if(parent!=i) st.add(parent); 
        }
        int components=st.size();
        return grid.length-components;

    }
    public static void main(String[] args) {
        
    }
}
