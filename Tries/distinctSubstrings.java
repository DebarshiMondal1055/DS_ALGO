package Tries;
class Node{
    Node[] links=new Node[26];

    public boolean containsKey(char ch){
        return links[ch-'a']!=null;
    }

    public void put(char ch,Node node){
        links[ch-'a']=node;
        return;
    }
}
public class distinctSubstrings {
    public static int countSubstrings(String s){
        int n=s.length();
        Node root=new Node();
        Node temp=root;
        int count=0;
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                if(!temp.containsKey(s.charAt(j))){
                    count++;
                    temp.put(s.charAt(j),new Node());
                }
            }
        }
        return count;
    }
    public static void main(String[] args) {

    }
}
