package Tries;
import java.util.*;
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
public class Trie {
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

    public boolean isPresent(String word){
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
    
}
