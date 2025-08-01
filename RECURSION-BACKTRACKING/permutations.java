import java.util.*;
public class permutations {
    public static void recursion(String s,String newWord,boolean[] taken,List<String> list){
        if(newWord.length()==s.length()){
            list.add(newWord);
            return;
        }
        for(int i=0;i<s.length();i++){
            if(!taken[i]){
                newWord+=s.charAt(i);
                taken[i]=true;
                recursion(s,newWord,taken,list);
                taken[i]=false;
                newWord=newWord.substring(0,newWord.length()-1);
            }
            
        }
    }
    public static List<String> findPermutations(String word){
        boolean taken[]=new boolean[word.length()];
        List<String> ans=new ArrayList<>();
        recursion(word,"",taken,ans);
        return ans;
    }
    public static void main(String[] args) {
        System.out.println(findPermutations("abc"));
    }
}
