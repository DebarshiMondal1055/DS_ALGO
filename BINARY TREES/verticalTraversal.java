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
    Tupple(TreeNode node,int r,int c){
        this.node=node;
        row=r;
        col=c;
    }
};
public class verticalTraversal {
    public static List<List<Integer>> verticalOrder(TreeNode root){
        Queue<Tupple> q=new LinkedList<>();
        TreeMap<Integer,TreeMap<Integer,PriorityQueue<Integer>>> mpp=new TreeMap<>();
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
            mpp.put(x,new TreeMap<>());
            if(!mpp.get(x).containsKey(y))
            mpp.get(x).put(y,new PriorityQueue<>());
            mpp.get(x).get(y).offer(node.val);
        }
        List<List<Integer>> vertical=new LinkedList<>();
        for(TreeMap<Integer,PriorityQueue<Integer>> ys : mpp.values()){
            List<Integer> subList=new LinkedList<>();
            for(PriorityQueue<Integer> nodes : ys.values()){
                subList.add(nodes.poll());
            }
            vertical.add(subList);
        }
        return vertical;
    }
    public static void main(String[] args) {
        
    }  
}
