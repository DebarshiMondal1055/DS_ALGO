import java.util.*;
public class searchIn2DMatrix {
    public static boolean search(int[][] matrix,int target){
        int sr=0;
        int sc=matrix[0].length-1;
        while(sr>=0 && sr<matrix.length && sc>=0 && sc<matrix[0].length){
            if(matrix[sr][sc]==target) return true;
            else if(matrix[sr][sc]<target) sr++;
            else sc--;
        }
        return false;
    }
    public static void main(String[] args) {
        int matrix[][]={{3,4,7,9},{12,13,16,18},{20,21,23,29}};
        System.out.println(search(matrix, 15));
    }
}
