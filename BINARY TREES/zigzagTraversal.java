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
public class zigzagTraversal {
    public static List<List<Integer>> zigzagOrder(TreeNode root){
        List<List<Integer>> zigzag=new LinkedList<>();
        Deque<TreeNode> dq=new ArrayDeque<TreeNode>();
        int count=1;
        dq.addFirst(root);
        while(!dq.isEmpty()){
            int n=dq.size();
            List<Integer> subList=new LinkedList<>();
            if(count%2==0){
               for(int i=0;i<n;i++){
                    TreeNode node=dq.pollLast();
                    if(node.right!=null)
                    dq.addFirst(node.right);
                    if(node.left!=null)
                    dq.addFirst(node);
                    subList.add(node.val);
               }
            }
            else{
                for(int i=0;i<n;i++){
                    TreeNode node=dq.pollFirst();
                    if(node.left!=null)
                    dq.addLast(node.right);
                    if(node.right!=null)
                    dq.addLast(node.right);
                    subList.add(node.val);
                }
            }
            zigzag.add(subList);
            count++;
        }
        return zigzag;
    }
    
    public static void main(String[] args) {
        TreeNode root=new TreeNode(1, null, null);
        root.left=new TreeNode(2, null, null);
        root.right=new TreeNode(3, null, null);
        root.left.left=new TreeNode(4,null,null);
        root.left.right=new TreeNode(5,null,null);
        root.right.right=new TreeNode(6, null, null);
        List<List<Integer>> ans=new LinkedList<>();
        ans=zigzagOrder(root);
        for(int i=0;i<ans.size();i++){
            System.out.println(ans.get(i)+" ");
        }   
    }
}
