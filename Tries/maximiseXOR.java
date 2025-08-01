package Tries;
class Node{
    Node links[]=new Node[2];
    Node(){}
    public boolean containsKey(int bit){
        return links[bit]!=null;
    }
    public void put(int bit,Node node){
        links[bit]=node;
    }
    public Node get(int bit){
        return links[bit];
    }
}

class Trie{
    Node root;
    Trie(){
        root=new Node();
    }
    public void insert(int n){
        Node temp=root;
        for(int i=31;i>=0;i--){
            int bit=(n>>i)&1;
            if(!temp.containsKey(bit))
            temp.put(bit,new Node());
            temp=temp.get(bit);

        }
    }
    public int getMax(int x){
        Node temp=root;
        int maxi=0;
        for(int i=31;i>=0;i--){
            int bit=(x>>i)&1;
            int required=1-bit;
            if(temp.containsKey(required)){
                maxi=maxi|(1<<i);
                temp=temp.get(required);
            }
            else{
                temp=temp.get(bit);
            }
        }
        return maxi;
    }
        

}

public class maximiseXOR {
    public static int maximumXOR(int[] arr1,int[] arr2){
        Trie t=new Trie();
        for(int it:arr1){
            t.insert(it);
        }
        int maxXOR=0;
        for(int it:arr2){
            maxXOR=Math.max(maxXOR,t.getMax(it));
        }
        return maxXOR;

    }
    public static void main(String[] args) {
        
    }
}
