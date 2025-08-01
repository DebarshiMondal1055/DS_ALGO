import java.util.*;
class TreeNode{
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int val,TreeNode left,TreeNode right){
        this.val=val;
        this.left=left;
        this.right=right;
    }
};
public class largestBST {
    public static boolean isValid(TreeNode root,int min,int max){
        if(root==null) return true;
        if(root.val>max || root.val<min) return false;
        return isValid(root.left,min,root.val) && isValid(root.right,root.val,max);
        
    }
    public static int sizeofTree(TreeNode root){
        if(root==null) return 0;
        return 1+sizeofTree(root.left)+sizeofTree(root.right);
    }
    public static int largestSubTree(TreeNode root){
        if(root==null) return 0;
        if(isValid(root,Integer.MIN_VALUE,Integer.MAX_VALUE)){
            return sizeofTree(root);
        }
        int left=largestSubTree(root.left);
        int right=largestSubTree(root.right);
        return Math.max(left,right);
    }
    public static void main(String[] args) {
        
    }
}
