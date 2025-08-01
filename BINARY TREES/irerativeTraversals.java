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
class Pair{
    TreeNode node;
    int num;
    Pair(TreeNode n,int m){
        node=n;
        num=m;
    }
};
public class irerativeTraversals {
    public static List<Integer> postorderTraversal(TreeNode root){
        Stack<TreeNode> st1=new Stack<>();
        Stack<TreeNode> st2=new Stack<>();
        List<Integer> postorder=new LinkedList<>(); 
        st1.push(root);
        while(!st1.isEmpty()){
            TreeNode node=st1.peek();
            st1.pop();
            if(node.left!=null)
            st1.push(node.left);
            if(node.right!=null)
            st1.push(node.right);
            st2.push(node);
        }
        while(!st2.isEmpty()){
             postorder.add(st2.peek().val);
             st2.pop();
        }
        return postorder;
    }
    public static List<Integer> inorderTraversal(TreeNode root){
        Stack<TreeNode> st=new Stack<>();
        List<Integer> inorder=new LinkedList<>();
        TreeNode node=root;
        while(true){
            if(node!=null){
                st.push(node);
                node=node.left;
            }
            else{
                if(st.isEmpty())
                break;
                node=st.peek();
                st.pop();
                inorder.add(node.val);
                node=node.right;
            }
        }
        return inorder;
    }

    public static List<Integer> preorderTraversal(TreeNode root){
        Stack<TreeNode> st=new Stack<>();
        List<Integer> preorder=new LinkedList<>();
        st.push(root);
        while(!st.isEmpty()){
            TreeNode node=st.peek();
            st.pop();
            if(node.right!=null)
            st.push(node.right);
            if(node.left!=null)
            st.push(node.left);
            preorder.add(node.val);
        }
        return preorder;
    }
    
    public static List<Integer> postorderTraversal2(TreeNode root){
        Stack<TreeNode> st=new Stack<>();
        List<Integer> postorder=new LinkedList<>();
        TreeNode node=root;
        while(node!=null || !st.isEmpty()){
            if(node!=null){
                st.push(node);
                node=node.left;
            }
            else{
                TreeNode temp=st.peek().right;
                
                if(temp==null){
                    temp=st.peek();
                    st.pop();
                    postorder.add(temp.val);    
                    while(!st.isEmpty() && temp==st.peek().right){
                        temp=st.peek();
                        st.pop();
                        postorder.add(temp.val);
                    }
                }
                else{
                    node=temp;
                }
            }
        }
        return postorder;
    }
    
    
    public static List<Integer> allTraversals(TreeNode root){
        Stack<Pair> st=new Stack<>();
        List<Integer> preorder=new LinkedList<>();
        List<Integer> inorder=new LinkedList<>();
        List<Integer> postorder=new LinkedList<>();
        st.push(new Pair(root,1));
        while(!st.isEmpty()){
            if(st.peek().num==1){
                preorder.add(st.peek().node.val);
                st.peek().num++;
                if(st.peek().node.left!=null)
                st.push(new Pair(st.peek().node.left,1));

            }
            else if(st.peek().num==2){
                inorder.add(st.peek().node.val);
                st.peek().num++;
                if(st.peek().node.right!=null)
                st.push(new Pair(st.peek().node.left,1));
            }
            else{
                postorder.add(st.peek().node.val);
                st.pop();
            }
        }
        return preorder; 
    }
    public static void main(String[] args) {
        TreeNode root=new TreeNode(1, null, null);
        root.left=new TreeNode(2, null, null);
        root.right=new TreeNode(3,null,null);
        root.left.left=new TreeNode(4, null, null);
        root.left.right=new TreeNode(5, null, null);
        root.right.left=new TreeNode(6, null, null);
        root.right.left.right=new TreeNode(7, null, null);
        root.right.left.right.right=new TreeNode(8, null, null);
        List<Integer> ans=new LinkedList<>();
        ans=postorderTraversal2(root);
        for(int i=0;i<ans.size();i++){
            System.out.print(ans.get(i)+" ");
        }
    }
}
