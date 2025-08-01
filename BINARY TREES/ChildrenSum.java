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
public class ChildrenSum {
    public static void satisfiesProperty(TreeNode root){
       if(root==null)
       return;
       int child=0;
       if(root.left!=null)
       child+=root.left.val;
       if(root.right!=null)
       child+=root.right.val;     
       if(root.val<=child)
       root.val=child;
       else{
         if(root.right!=null)
         root.right.val=root.val;
         if(root.left!=null)
         root.left.val=root.val;
       }
       satisfiesProperty(root.left);
       satisfiesProperty(root.right);
       int total=0;
       if(root.left!=null)
       total+=root.left.val;
       if(root.right!=null)
       total+=root.right.val;
       if(root.left!=null || root.right!=null)
       root.val=total;
    }
    public static void main(String[] args) {
        
    }
}
