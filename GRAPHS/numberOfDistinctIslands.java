package GRAPHS;
import java.util.*;
public class numberOfDistinctIslands {
    public static int dfs(int[][] grid,boolean[][] vis,int row,int col){
        
        vis[row][col]=true;
        int size=0;
        int delrow[]={+1,0,-1,0};
        int delcol[]={0,+1,0,-1};
        for(int i=0;i<4;i++){
            int nrow=row+delrow[i];
            int ncol=col+delcol[i];
            if(nrow>=0 && nrow<grid.length && ncol>=0 && ncol<grid[0].length && grid[nrow][ncol]=='1' && !vis[nrow][ncol])
            size=1+dfs(grid,vis,nrow,ncol);
            else
            return 1;
        }
        return size;
    }
    public static int numDistinctIslands(int[][] grid){
        boolean[][] vis=new boolean[grid.length][grid[0].length];
        HashMap<Integer,Integer> mpp=new HashMap<>();
        int count=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==1 && !vis[i][j]){
                    int size=dfs(grid,vis,i,j);
                    if(!mpp.containsKey(size)){
                        count++;
                    }
                    else
                    mpp.put(size,1);
                }
            }
        }
        return count;
    }
    public static void main(String[] args) {
        
    }
}
