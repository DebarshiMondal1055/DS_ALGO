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

}
public class numberOfIslandsDSU {
    public List<Integer> numberOfIslands(int n,int m,int[][] queries){
        int vis[][]=new int[n][m];
        int delrow[]={-1,0,+1,0};
        int delcol[]={0,+1,0,-1};
        DisjointSet ds=new DisjointSet(n*m);
        int num=0;
        List<Integer> ans=new LinkedList<>();
        for(int i=0;i<queries.length;i++){
            int row=queries[i][0];
            int col=queries[i][1];
            vis[row][col]=1;
            num++;
            
            for(int j=0;j<4;j++){
               int nrow=delrow[j]+row;
               int ncol=delcol[j]+col;
               if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && vis[nrow][ncol]==1){
                  if(ds.findUParent(m*row+col)!=ds.findUParent(m*nrow+ncol)){
                    num--;
                    ds.findUnionByRank(m*row+col, m*nrow+ncol);
                  }
               }
            }
            ans.add(num);
        }    
        return ans;   
    }
    public static void main(String[] args) {
        
    }
}
