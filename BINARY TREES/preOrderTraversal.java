import java.util.*;
class Node{
    int data;
    Node left;
    Node right;
    Node(int val,Node l,Node r){
        data=val;
        left=l;
        right=r;
    }
};

public class preOrderTraversal {
    public static void  preordertraverse(Node root,List<Integer> arr){
         if(root==null){
            return;
         }
         arr.add(root.data);
         preordertraverse(root.left, arr);
         preordertraverse(root.right, arr);
         return;
    }
    public static void inorderTraversal(Node root,List<Integer> arr){
        if(root==null)
        return;
        inorderTraversal(root.left,arr);
        arr.add(root.data);
        inorderTraversal(root.right,arr);
        return;
    }

    public static void postorderTraversal(Node root,List<Integer> arr){
        if(root==null)
        return ;
        postorderTraversal(root.left, arr);
        postorderTraversal(root.right, arr);
        arr.add(root.data);
        return;
    }
    public static List<List<Integer>> BFS(Node root){
           Queue<Node> level=new LinkedList<>();
           List<List<Integer>> ans=new LinkedList<>();
           if(root==null)
           return ans;
           level.add(root);
           while(!level.isEmpty()){
             int n=level.size();
             List<Integer> subList=new LinkedList<>();
             for(int i=0;i<n;i++){
                Node node=level.poll();
                if(node.left!=null)
                level.add(node.left);
                if(node.right!=null)
                level.add(node.right);
                subList.add(node.data);
             }
             ans.add(subList);
           }
           return ans;
    }
    public static void main(String[] args) {
        Node root=new Node(1,null,null);
        root.left=new Node(2,null,null);
        root.right=new Node(3,null,null);
        root.left.left=new Node(4,null,null);
        root.left.right=new Node(5,null,null);
        root.left.right.left=new Node(6,null,null);
        root.right.left=new Node(7,null,null);
        root.right.right=new Node(8,null,null);
        root.right.right.left=new Node(9,null,null);
        root.right.right.right=new Node(10,null,null);
        List<List<Integer>> ans=new LinkedList<>();
        ans=BFS(root);
        for(int i=0;i<ans.size();i++){
            System.out.print(ans.get(i)+" ");
        }
    }
}
