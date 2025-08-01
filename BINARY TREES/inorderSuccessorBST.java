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
public class inorderSuccessorBST {
    public static TreeNode inorderSuccessor(TreeNode root,int val){
         if(root.val==val)
         return root.right;
         TreeNode curr=root;
         TreeNode prev=null;
         while(curr!=null){
            if(val==curr.val)
            break;
            if(val>curr.val){
                prev=curr;
                curr=curr.right;
            }
            else{
                prev=curr;
                curr=curr.left;
            }
        }
        if(curr.right==null || prev.val<curr.right.val)
        return prev;
        return curr.right;
    }
    public static void main(String[] args) {
        
    }
}
