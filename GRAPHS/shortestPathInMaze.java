package GRAPHS;
import java.util.*;
class Tupple{
    int distance;
    int row;
    int col;
    Tupple(int d,int r,int c){
        distance=d;
        row=r;
        col=c;
    }
}
class Pair{
    int row;
    int col;
    Pair(int r,int c){
        row=r;
        col=c;
    }
}
public class shortestPathInMaze {
    public int findMinDistance(int[][] grid,Pair s,Pair d){
        int[][] dist=new int[grid.length][grid[0].length];
        for(int[] it:dist){
            Arrays.fill(it,Integer.MAX_VALUE);
        }
        dist[s.row][s.col]=0;
        Queue<Tupple> q=new LinkedList<>();
        q.offer(new Tupple(0,s.row,s.col));
        int nrow[]={-1,0,+1,0};
        int ncol[]={0,+1,0,-1};
        while(!q.isEmpty()){
            int crow=q.peek().row;
            int ccol=q.peek().col;
            int distance=q.peek().distance;
            if(crow==d.row && ccol==d.col){
                return distance;
            }
            
            for(int i=0;i<4;i++){
                int delrow=crow+nrow[i];
                int delcol=ccol+ncol[i];
                if(delrow>=0 && delrow<grid.length && delcol>=0 && delcol<grid[0].length && grid[delrow][delcol]==1 && distance+1<dist[delrow][delcol]){
                    dist[delrow][delcol]=1+distance;
                    q.offer(new Tupple(dist[delrow][delcol],delrow,delcol));
                }
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        
    }
}
