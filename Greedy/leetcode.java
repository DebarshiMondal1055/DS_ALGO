import java.io.*;
import java.util.*;

public class leetcode {
    public int delrow[]={-1,0,+1,0};
    public int delcol[]={0,+1,0,-1};
    public boolean dfs(int row,int col,boolean[][] vis,int index,char[][] board,String word){
        if(index==word.length()) return true;
        vis[row][col]=true;
        for(int i=0;i<4;i++){
            int nrow=delrow[i]+row;
            int ncol=delcol[i]+col;
            if(nrow>=0 && nrow<board.length && ncol>=0 && ncol<board[0].length && !vis[nrow][ncol] && board[nrow][ncol]==word.charAt(index+1)){
                if(dfs(nrow,ncol,vis,index+1,board,word)==true) return true;
            }
        }
        return false;
    }
    public boolean exist(char[][] board, String word) {
        int m=board.length;
        int n=board[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(board[i][j]==word.charAt(0)){
                    boolean vis[][]=new boolean[m][n];
                    if(dfs(i,j,vis,0,board,word)==true) return true;
                }
            }
        }
        return false;
    }
    

    public static void main(String[] args) {
        System.out.println(2^1^10^6^4);
    }
}

