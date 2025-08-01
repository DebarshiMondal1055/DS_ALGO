import java.util.*;
public class celebrityProblem {
    public static int celebrity(int[][] matrix){
        int n=matrix.length;
        int top=0;
        int down=n-1;
        while(top<down){
            if(matrix[top][down]==1)
            top++;
            else if(matrix[down][top]==1)
            down--;
            else{
                top++;
                down++;
            }
        }
        int ans=0;
        for(int i=0;i<n;i++){
            if(matrix[top][i]==0 && matrix[i][top]==1){
              ans=i;
            } 
            else{
                return -1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int matrix[][]={{0,1,1,0},{0,0,0,0},{0,1,0,0},{1,1,0,0}};
        int ans=celebrity(matrix);
        System.out.println(ans);   
    }
}
