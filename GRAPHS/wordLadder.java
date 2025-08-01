package GRAPHS;
import java.util.*;
class Pair{
    String str;
    int lvl;
    Pair(String s,int l){
        str=s;
        lvl=l;
    }
};
public class wordLadder {
    public int wordLadderLength(String beginWord,String endWord,List<String> wordList){
        Queue<Pair> q=new LinkedList<>();
        q.offer(new Pair(beginWord,1));
        Set<String> st=new HashSet<>();
        for(int i=0;i<wordList.size();i++){
            st.add(wordList.get(i));
        }
        while(!q.isEmpty()){
            Pair p=q.poll();
            String word=p.str;
            int level=p.lvl;
            if(word.equals(endWord)) return level;
            for(int i=0;i<word.length();i++){
                for(char ch='a';ch<='z';ch++){
                    char[] newWord=word.toCharArray();
                    newWord[i]=ch;
                    if(st.contains(new String(newWord))){
                        q.offer(new Pair(new String(newWord),level+1));
                        st.remove(new String(newWord));
                    }
                }
            }
        }
        return 0;
    }
    public static void main(String[] args) {

    }
}
