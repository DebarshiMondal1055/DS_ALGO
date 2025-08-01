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
public class pathToNode {
    public static boolean findNodes(TreeNode root,int target,List<Integer> ans){
        if(root==null)
        return false;
        ans.add(root.val);
        if(root.val==target)
        return true;
        if(findNodes(root.left,target,ans)||findNodes(root.right,target,ans)){
            return true;
        }
        ans.remove(ans.size()-1);
        return false;
    } 
    public static void main(String[] args) {
                
    }
}
