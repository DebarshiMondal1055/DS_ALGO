public class cherryPickup2 {
    public int choices[]={-1,0,+1};
    public int solve(int row,int col1,int col2,int[][] matrix,int[][][] dp){
        int m=matrix[0].length;
        if(col1<0 || col1>=m || col2<0 || col2>=m) return -1;
        if(row==matrix.length-1){
            if(col1==col2) return matrix[row][col1];
            else return matrix[row][col1]+matrix[row][col2];
        }
        if(dp[row][col1][col2]!=-1)return dp[row][col1][col2]; 
        int ans=0;
        for(int j1=0;j1<3;j1++){
            for(int j2=0;j2<3;j2++){
                if(col1==col2){
                    ans=Math.max(ans,matrix[row][col1]+solve(row+1,col1+choices[j1],col2+choices[j2],matrix,dp));
                }
                else{
                    ans=Math.max(ans,matrix[row][col1]+matrix[row][col2]+solve(row+1,col1+choices[j1],col2+choices[j2],matrix,dp));
                }
            }
        }
        return dp[row][col1][col2]= ans;

    }
    public int cherryPickup(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int dp[][][]=new int[n][m][m];
        // for(int i=0;i<n;i++){
        //     for(int j=0;j<m;j++){
        //         for(int k=0;k<m;k++){
        //             dp[i][j][k]=-1;
        //         }
        //     }
        // }
        // int ans=solve(0,0,m-1,grid,dp);
        // return ans; 
        for(int j1=0;j1<m;j1++){
            for(int j2=0;j2<m;j2++){
                if(j1==j2){
                    dp[n-1][j1][j1]=grid[n-1][j1];
                }
                else
                    dp[n-1][j1][j2]=grid[n-1][j1]+grid[n-1][j2];
            }
        }

        for(int row=n-2;row>=0;row--){
            for(int col1=0;col1<m;col1++){
                for(int col2=0;col2<m;col2++){
                    for(int j1=0;j1<3;j1++){
                       for(int j2=0;j2<3;j2++){
                        if(col1==col2){
                        dp[row][col1][col2]=Math.max(dp[row][col1][col2],grid[row][col1]+dp[row+1][col1+choices[j1]][col2+choices[j2]]);
                    }
                        else{
                        dp[row][col1][col2]=Math.max(dp[row][col1][col2],grid[row][col1]+grid[row][col2]+dp[row+1][col1+choices[j1]][col2+choices[j2]]);
                    }
            }
        }
                }
            }
        }
        int ans=Integer.MIN_VALUE;
        for()
    }
    public static void main(String[] args) {
        
    }
}
