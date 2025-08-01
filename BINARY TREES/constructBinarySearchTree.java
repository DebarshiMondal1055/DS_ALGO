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
public class constructBinarySearchTree {
    public static TreeNode getTree(int[] preorder,int psi,int pei,int[] inorder,int isi,int iei,Map<Integer,Integer> mpp){
        if(psi>pei || isi>iei) return null;
        TreeNode root=new TreeNode(preorder[psi], null, null);
        int index=mpp.get(preorder[psi]);
        int numsleft=index=isi;
        root.left=getTree(preorder,psi+1,psi+numsleft,inorder,isi,index-1,mpp);
        root.right=getTree(preorder,psi+numsleft+1,pei,inorder,index+1,iei,mpp);

        return root;
    }
    public static TreeNode contructTree(int[] preorder){
        int[] inorder=preorder;
        Arrays.sort(inorder);
        Map<Integer,Integer> mpp=new HashMap<>();
        for(int i=0;i<inorder.length;i++){
            mpp.put(inorder[i],i);
        }
        TreeNode root=getTree(preorder,0,preorder.length-1,inorder,0,inorder.length-1,mpp);
        return root;
    }
    public static void main(String[] args) {
    
  }   
}
