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
class Tupple{
    TreeNode node;
    int row;
    int col;
    Tupple(TreeNode node,int row,int col){
        this.node=node;
        this.row=row;
        this.col=col;
    }
};
public class topVeiewBinaryTree {
    public static List<Integer> topView(TreeNode root){
        Queue<Tupple> q=new LinkedList<>();
        HashMap<Integer,TreeNode> mpp=new HashMap<>();
        q.add(new Tupple(root, 0, 0));
        while(!q.isEmpty()){
            Tupple tupple=q.poll();
            TreeNode node=tupple.node;
            int x=tupple.row;
            int y=tupple.col;
            if(node.left!=null)
            q.add(new Tupple(node.left, x-1, y+1));
            if(node.right!=null)
            q.add(new Tupple(node.right, x+1, y+1));
            if(!mpp.containsKey(x))
            mpp.put(x,node);
        }
        List<Integer> top=new LinkedList<>();
        for(Map.Entry<Integer,TreeNode> entry:mpp.entrySet()){
            top.add(entry.getValue().val);
        }
        return top;
    }
    public static void main(String[] args) {
        
    }
}
