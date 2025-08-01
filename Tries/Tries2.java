package Tries;
class Node{
    Node links[]=new Node[26];
    int cntEndsWith=0;
    int cntPrefix=0;
    Node(){}
    public boolean containsKey(char ch){
        return links[ch-'a']!=null;
    }
    public Node get(char ch){
        return links[ch-'a'];
    }
    public void put(char ch,Node node ){
        links[ch-'a']=node;
    }
    public void increaseEnd(){
        cntEndsWith++;
    }
    public void increasePrefix(){
        cntPrefix++;
    }
    public void decreasePrefix(){
        cntPrefix--;
    }
    public void decreaseEnd(){
        cntEndsWith--;
    }
    public int getEnd(){
        return this.cntEndsWith;
    }
    public int getPrfix(){
        return this.cntPrefix;
    }
}
public class Tries2 {
    Node root;
    Tries2(){
        root=new Node();
    }

    public void insert(String word){
        int n=word.length();
        Node temp=root;
        for(int i=0;i<n;i++){
            if(!temp.containsKey(word.charAt(i))){
                temp.put(word.charAt(i),new Node());
            }
            temp=temp.get(word.charAt(i));
            temp.increasePrefix();
        }
        temp.increaseEnd();
    }

    public int countWordEqualTo(String word){
        int n=word.length();
        Node temp=root;
        for(int i=0;i<n;i++){
            if(!temp.containsKey(word.charAt(i))){
                return 0;
            }
            temp=temp.get(word.charAt(i));
        }
        return temp.getEnd();
    }

    public int countWordStartsWith(String word){
        int n=word.length();
        Node temp=root;
        for(int i=0;i<n;i++){
            if(!temp.containsKey(word.charAt(i))){
                return 0;
            }
            temp=temp.get(word.charAt(i));
        }
        return temp.getPrfix();
    }

    public void erase(String word){
        int n=word.length();
        Node temp=root;
        for(int i=0;i<n;i++){
            temp=temp.get(word.charAt(i));
            temp.decreasePrefix();
        }
        temp.decreaseEnd();
    }


}
