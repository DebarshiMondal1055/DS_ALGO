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
public class nodesAtDistanceK {
    public static void getParents(TreeNode root,Map<TreeNode,TreeNode> mpp){
        Queue<TreeNode> q =new LinkedList<>();
        q.add(root);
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
    public static List<Integer> distanceK(TreeNode root,TreeNode target,int k){
    HashMap<TreeNode,Boolean> visited=new HashMap<>();
    Queue<TreeNode> q=new LinkedList<>();
    HashMap<TreeNode,TreeNode> parent=new HashMap<>();
    List<Integer> ans=new LinkedList<>();
    getParents(root,parent);
    visited.put(target,true);
    q.offer(target);
    int dist=0;
    while(dist<=k){
        int n=q.size();
        for(int i=0;i<n;i++){
            TreeNode node=q.poll();
            if(node.left!=null && !visited.containsKey(node.left)){
                q.offer(node.left);
                visited.put(node.left,true);
            }
            if(node.right!=null && !visited.containsKey(node.right)){
                q.offer(node.right);
                visited.put(node.right,true);
            }
            if(parent.get(node)!=null && !visited.get(parent.get(node))){
                q.offer(parent.get(node));
                visited.put(parent.get(node),true);
            }
        }
        dist++;
    }
    while(!q.isEmpty()){
        ans.add(q.poll().val);
    }

    return ans;
  }
    public static void main(String[] args) {
    
  }  
}
