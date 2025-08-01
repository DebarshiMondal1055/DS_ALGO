package GRAPHS;
import java.util.*;
public class convert0TOX {
    private static void dfs(char[][] mat,boolean[][] vis,int row,int col){
        vis[row][col]=true;
        int delrow[]={+1,0,-1,0};
        int delcol[]={0,+1,0,-1};
        for(int i=0;i<4;i++){
            int nrow=row+delrow[i];
            int ncol=col+delcol[i];
            if(nrow>=0 && nrow<mat.length && ncol>=0 && ncol<mat[0].length && mat[nrow][ncol]=='X' && !vis[nrow][ncol])
               dfs(mat,vis,nrow,ncol);
            
        }
        return;
    }
    public static char[][] convert(char[][] mat){
        boolean[][] vis=new boolean[mat.length][mat[0].length];
        int i=0;
        for(int j=0;j<mat[0].length;j++){
            if(mat[i][j]=='0'){
                dfs(mat,vis,i,j);
            }
        }
        int j=mat[0].length-1;
        for(i=1;i<mat.length;i++){
            if(mat[i][j]=='0')
            dfs(mat,vis,i,j);
        }
        i=mat.length-1;
        for(j=mat[0].length-2;j>=0;j--){
            if(mat[i][j]=='0')
            dfs(mat,vis,i,j);
        }
        j=0;
        for(i=1;i<mat.length-1;i++){
            if(mat[i][j]=='0')
            dfs(mat,vis,i,j);
        }
        for(i=1;i<mat.length-1;i++){
            for(j=1;j<mat[0].length-1;j++){
                if(!vis[i][j])
                mat[i][j]='X';
            }
        }
        return mat;
    }
    public static void main(String[] args) {
        
    }
}
