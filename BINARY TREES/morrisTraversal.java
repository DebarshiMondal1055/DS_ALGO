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
public class morrisTraversal {
    public static List<Integer> inorderMorrisTraversal(TreeNode root){
        TreeNode curr=root;
        List<Integer> inorder=new LinkedList<>();
        while(curr!=null){
            if(curr.left==null){
                inorder.add(curr.val);
                curr=curr.right;
            }
            else{
                TreeNode leftNode=curr.left;
                while(leftNode.right!=null && leftNode.right!=curr){
                    leftNode=leftNode.right;
                }
                if(leftNode.right==null){
                    leftNode.right=curr;
                    curr=curr.left;
                }
                else{
                    leftNode.right=null;
                    inorder.add(curr.val);
                    curr=curr.right;
                }
            }
        } 
        return inorder;
    }
    public static void main(String[] args) {
        
    }
}
