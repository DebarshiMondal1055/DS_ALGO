import java.util.*;
public class KMP {
    public static int[] computeLPS(String s){
        int m=s.length();
        int LPS[]=new int[m];
        int length=0;
        for(int i=1;i<m;i++){
            char ch=s.charAt(i);
            if(ch==s.charAt(length)){
                length++;
                LPS[i]=length;
                i++;
            }
            else{
                if(length!=0) length--;
                else{
                    LPS[i]=0;
                    i++;
                }
            }
        }
        return LPS;
    } 
    public static List<Integer> occurrences(String s ,String pattern){
        int n=s.length();
        int m=pattern.length();
        int LPS[]=computeLPS(pattern);
        int i=0;
        int j=0;
        List<Integer> result=new ArrayList<>();
        while(i<n){
            if(s.charAt(i)==pattern.charAt(j)){
                i++;
                j++;
            }
            if(j==m){
                result.add(i-j);
                j=LPS[j-1];
            }
            else if(s.charAt(i)!=pattern.charAt(j)){
                if(j!=0){
                    j=LPS[j-1];
                }
                else{
                    i++;
                }
            }
        }
        return result;
    } 
    public List<Integer> beautifulIndices(String s, String a, String b, int k) {
        List<Integer> aIndices=occurrences(s, a);
        List<Integer> bIndices=occurrences(s, b);
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<aIndices.size();i++){
            for(int j=0;j<bIndices.size();j++){
                if(Math.abs(i-j)<=k){
                    ans.add(i);
                    break;
                }
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        String s="geekxgeek";
        System.out.println(occurrences(s, "geek"));
    }
}
