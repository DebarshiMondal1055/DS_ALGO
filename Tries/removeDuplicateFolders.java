package Tries;
import java.util.*;
class Node{
    String val;
    HashMap<String,Node> children;
    String subFolder="";
    Node(String val){
        this.val=val;
        children=new HashMap<>();
    }
    public boolean containsKey(String s){
        return children.containsKey(s);
    }

    public void put(String s){
        children.put(s,new Node(s)); 
    }
    public Node get(String s){
        return children.get(s);
    }
}
class Trie{
    Node root;
    Trie(){
        root=new Node("/");
    }
    public void insert(List<String> path){
        Node temp=root;
        for(String p:path){
            if(!temp.children.containsKey(p)){
                temp.put(p);
            }
            temp=temp.get(p);
        }
    }

}

public class removeDuplicateFolders {
    public String populate(Node root,HashMap<String,Integer> map){
        List<String[]> subFolderPaths=new ArrayList<>();
        for(HashMap.Entry<String,Node> child:root.children.entrySet()){
            String childVal=child.getKey();
            Node childNode=child.getValue();
            String subFolderResult=populate(childNode, map);
            subFolderPaths.add(new String[]{childVal,subFolderResult});
        }
        Collections.sort(subFolderPaths,(x,y)->x[0].compareTo(y[0]));
        String completePath="";
        for(String[] it:subFolderPaths){
            completePath+="("+it[0]+it[1]+")";
        }
        root.subFolder=completePath;
        if(completePath.length()!=0)
        map.put(completePath,map.getOrDefault(completePath,0)+1);
        return completePath;
    }
    public void removeDuplicates(Node root, HashMap<String, Integer> map) {
        java.util.Iterator<Map.Entry<String, Node>> iter = root.children.entrySet().iterator();
        while (iter.hasNext()) {
            Map.Entry<String, Node> entry = iter.next();
            Node childNode = entry.getValue();
            if (childNode.subFolder.length() != 0 && map.get(childNode.subFolder) > 1) {
                iter.remove(); 
            } else {
                removeDuplicates(childNode, map);
            }
        }
    }

    public void contructResult(Node root,List<String> path,List<List<String>> ans){
        for(HashMap.Entry<String,Node> child:root.children.entrySet()){
            String childName=child.getKey();
            Node childNode=child.getValue();
            path.add(childName);
            ans.add(new ArrayList<>(path));
            contructResult(childNode, path, ans);
            path.removeLast();
        }
        return;
    }

    public List<List<String>> deleteDuplicateFolder(List<List<String>> paths) {
        Trie t=new Trie();
        for(List<String> path:paths){
            t.insert(path);
        }
        HashMap<String,Integer> map=new HashMap<>();
        populate(t.root,map);
        removeDuplicates(t.root,map);
        List<List<String>> ans=new ArrayList<>();
        List<String> path=new ArrayList<>();
        contructResult(t.root,path,ans);
        return ans;
    }
    public static void main(String[] args) {
        
    }
}
