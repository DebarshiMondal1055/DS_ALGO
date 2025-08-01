import java.util.*;
public class test {
    public static void main(String[] args) {
        Deque<String> dq1=new ArrayDeque<>();
        Deque<String> dq2=new ArrayDeque<>();
        String s1="eTUny i b R UFKQJ EZx JBJ Q xXz";
        String s2="eTUny i R EZx JBJ xXz";
        s1=s1+" ";
        s2=s2+" ";
        int n1=0;
        int n2=0;
        int si=0;
        for(int i=0;i<s1.length();i++){
            if(s1.charAt(i)==' '){
                String word=s1.substring(si,i);
                dq1.add(word);
                si=i+1;
                n1++;
            }
        }
        si=0;
        for(int i=0;i<s2.length();i++){
            if(s2.charAt(i)==' '){
                String word=s2.substring(si,i);
                dq2.push(word);
                si=i+1;
                n2++;
            }
        }
        System.out.println(n1);
        System.out.println(n2);
        System.out.println(dq1);
        System.out.println(dq2);
        if(n1>n2){
            while(dq1.peekLast().equals(dq2.peekLast())){
                dq1.removeLast();
                dq2.removeLast();
            }
            if(dq2.isEmpty())
            System.out.println(true);
            if(dq2.getLast().equals(dq1.getFirst()))
                System.out.println(true);
        }
        System.out.println(false);
    }
}
