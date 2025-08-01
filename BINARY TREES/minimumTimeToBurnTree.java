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
public class minimumTimeToBurnTree {
    public static void getParents(TreeNode root,Map<TreeNode,TreeNode> mpp){
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            TreeNode node=q.poll();
            if(node.left!=null){
              q.offer(node.left);
              mpp.put(node.left,node);
            }
            if(node.right!=null){
                q.offer(node.right);
                mpp.put(node.right,node);
            }
        }
        return;
    }
    public static int minimumTime(TreeNode root,TreeNode target){
        Queue<TreeNode> q=new LinkedList<>();
        HashMap<TreeNode,TreeNode> parent=new HashMap<>();
        HashMap<TreeNode,Boolean> visited=new HashMap<>();
        visited.put(target,true);
        int time=0;
        getParents(root,parent);
        q.offer(target);
        while(!q.isEmpty()){
            TreeNode node=q.poll();
            int n=q.size();
            for(int i=0;i<n;i++){
                if(node.left!=null && !visited.containsKey(node.left)){
                    q.offer(node.left);
                    visited.put(node.left,true);
                }
                if(node.right!=null && !visited.containsKey(node.right)){
                    q.offer(node.right);
                    visited.put(node.right,true);
                }
                if(parent.get(node)!=null && !visited.containsKey(parent.get(node))){
                    q.offer(parent.get(node));
                    visited.put(parent.get(node), true);
                }
            }
            time++;
        }
        return time;
    }
    public static void main(String[] args) {
        TreeNode root=new TreeNode(1, null, null);
        root.left=new TreeNode(2, null, null);
        root.right=new TreeNode(3, null, null);
        root.left.left=new TreeNode(4, null, null);
        root.left.left.right=new TreeNode(7, null, null);
        root.right.left=new TreeNode(5, null, null);
        root.right.right=new TreeNode(6, null, null);
        int ans=minimumTime(root, root.left);
        System.out.println(ans);        
    }
}
