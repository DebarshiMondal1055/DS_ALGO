import java.util.*;
public class convert2Binary {
    public static String Binary(int x){
        if(x==1) return "1";
        int bit=x%2;
        return Binary(x/2)+Integer.toString(bit);
    }
    public static void main(String[] args) {
        System.out.println(Binary(13));
    }    
}
