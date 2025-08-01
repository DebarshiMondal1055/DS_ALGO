package Tries;
class Node{
    Node links[]=new Node[26];
    boolean flag=false;
    public boolean containsKey(char ch){
        return links[ch-'a']!=null;
    }
    Node get(char ch){
        return links[ch-'a'];
    }
    void put(char ch,Node node){
        links[ch-'a']=node;
    }

    void setEnd(){
        this.flag=true;
    }

    boolean isEnd(){
        return this.flag;
    }

}
class Trie {
    Node root;
    Trie(){
        root=new Node();
    }

    public void insert(String word){
        int n=word.length();
        Node temp=root;
        for(int i=0;i<n;i++){
            char ch=word.charAt(i);
            if(!temp.containsKey(ch)){
                temp.put(ch,new Node());
            }   
            temp=temp.get(ch);
        }
        temp.setEnd();
    }

    public boolean search(String word){
        Node temp=root;
        int n=word.length();
        for(int i=0;i<n;i++){
            if(!temp.containsKey(word.charAt(i))) return false;
            temp=temp.get(word.charAt(i));
        }
        return temp.isEnd();

    }
    public boolean startsWith(String prefix){
        Node temp=root;
        int n=prefix.length();
        for(int i=0;i<n;i++){
            if(!temp.containsKey(prefix.charAt(i))) return false;
            temp=temp.get(prefix.charAt(i));
        }
        return temp!=null;
    }

    public boolean allPrefixPresent(String word){
        int n=word.length();
        Node temp=root;
        for(int i=0;i<n;i++){
            temp=temp.get(word.charAt(i));
            if(temp.flag==false) return false;
        }
        return true;
    }
    
}

public class longestStringWithAllPrefixes {
    public String longestString(String[] arr){
        Trie root=new Trie();
        for(String s:arr){
            root.insert(s);
        }
        int index=-1;
        int maxLength=0;
        for(int i=0;i<arr.length;i++){
            if(root.allPrefixPresent(arr[i]) && arr[i].length()>maxLength){
                index=i;
                maxLength=arr[i].length();
            }
        }

        return (index==-1)?"":arr[index];

    }
    public static void main(String[] args) {
        
    }
}
