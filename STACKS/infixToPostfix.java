import java.util.*;
public class infixToPostfix {
    public static String reverse(String s){
        String rev="";
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==')')
            rev='('+rev;
            else if(s.charAt(i)=='(')
            rev=')'+rev;
            else rev=s.charAt(i)+rev;
        }
        return rev;
    }
    public static int priority(char ch){
        if(ch=='^')
        return 3;
        else if(ch=='*' || ch=='/')
        return 2;
        else if(ch=='+'||ch=='-')
        return 1;
        else
        return -1;
    }
    public static String convertInfixToPostfix(String s){
        Stack<Character> st=new Stack<>();
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<s.length();i++){
             if(Character.isLetterOrDigit(s.charAt(i)))
             ans.append(s.charAt(i));
             else if(s.charAt(i)=='(')
             st.push(s.charAt(i));
             else if(s.charAt(i)==')'){
                while(st.empty()==false && st.peek()!='('){
                    ans.append(st.peek());
                    st.pop();
                }
                st.pop();
             }
             else{
                while(st.empty()==false && priority(s.charAt(i))<=priority(st.peek())){
                    ans.append(st.peek());
                    st.pop();
                }
                st.push(s.charAt(i));
             }
        }
        while(!st.empty()){
            ans.append(st.peek());
            st.pop();
        }
        return ans.toString();
    }
    public static String convertInfixToPrefix(String s){
        Stack<Character> st=new Stack<>();
        s=reverse(s);
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(Character.isLetterOrDigit(s.charAt(i)))
            ans.append(s.charAt(i));
            else if(s.charAt(i)=='(')
            st.push(s.charAt(i));
            else if(s.charAt(i)==')'){
                while(st.empty()==false && st.peek()!='('){
                    ans.append(st.peek());
                    st.pop();
                }
                st.pop();
            }
            else{
                if(s.charAt(i)=='^'){
                while(st.empty()==false && priority(s.charAt(i))<=priority(st.peek()) ){
                  ans.append(st.peek());
                  st.pop();  
                  }
                }
                while(st.empty()==false && priority(s.charAt(i))<priority(st.peek())){
                    ans.append(st.peek());
                    st.pop();
                }

                st.push(s.charAt(i));
            }
        }
        while(!st.empty()){
            ans.append(st.peek());
            st.pop();
        }
        return reverse(ans.toString());
    }
    
    public static String convertPostfixToInfix(String s){
        Stack <String> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            if(Character.isLetterOrDigit(s.charAt(i)))
            st.push(Character.toString(s.charAt(i)));
            else{
                String ans="";
                String t1=st.peek();
                st.pop();
                String t2=st.peek();
                st.pop();
                ans+="("+t1+s.charAt(i)+t2+")";
                st.push(ans);

            }
        }
        return st.peek();
    }
    
    public static String convertPrefixToInfix(String s){
        Stack<String> st=new Stack<>();
        for(int i=s.length()-1;i>=0;i--){
            if(Character.isLetterOrDigit(s.charAt(i)))
            st.push(Character.toString(s.charAt(i)));
            else{
                String ans="";
                String t1=st.peek();
                st.pop();
                String t2=st.peek();
                st.pop();
                ans+="("+t1+s.charAt(i)+t2 +")";
                st.push(ans);
            }
        }
        return st.peek();
    }
    
    public static String convertPostfixToPrefix(String s){
        Stack <String> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            if(Character.isLetterOrDigit(s.charAt(i)))
            st.push(Character.toString(s.charAt(i)));
            else{
                String ans="";
                String t1=st.peek();
                st.pop();
                String t2=st.peek();
                st.pop();
                ans+=s.charAt(i)+t2+t1;
                st.push(ans);
            }
        }
        return st.peek();
    }
    
    public static String convertPrefixToPostfix(String s){
        Stack<String> st=new Stack<>();
        for(int i=s.length()-1;i>=0;i--){
            if(Character.isLetterOrDigit(s.charAt(i)))
            st.push(Character.toString(s.charAt(i)));
            else{
            String ans="";
            String t1=st.peek();
            st.pop();
            String t2=st.peek();
            st.pop();
            ans+=t1+t2+s.charAt(i);
            st.push(ans);
            }
        }
        return st.peek();
    }
    public static void main(String[] args) {
        String s="/-AB*+DEF";
        String ans=convertPrefixToPostfix(s);      
        System.out.println(ans);
    }
}
