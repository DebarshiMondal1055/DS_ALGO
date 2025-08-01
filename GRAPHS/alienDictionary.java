package GRAPHS;
import java.util.*;;
public class alienDictionary {
    public boolean canFindOrder(String[] dict,int k){
        List<List<Integer>> adj=new LinkedList<>();
        for(int i=0;i<k;i++){
            adj.add(new LinkedList<>());
        }
        for(int it=0;it<dict.length-1;it++){
            int i=0;
            int j=0;
            while(i<dict[k].length() && j<dict[k+1].length()){
                if(dict[k].charAt(i)!=dict[k+1].charAt(j)){
                   adj.get(dict[k].charAt(i)-'a').add(dict[k+1].charAt(j)-'a');
                   break;
                }
            }
        }
        //apply toposort to get the order....

    }
    public static void main(String[] args) {
        
    }
}
