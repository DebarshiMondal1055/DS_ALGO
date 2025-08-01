import java.util.*;
public class convert2Decimal {
    public static int Decimal(String x){
        int sum=0;
        for(int i=0;i<x.length();i++){
            sum=sum+(int)Math.pow(2,x.length()-i-1)*(x.charAt(i)-'0');
        }
        return sum;
    }
    public static void main(String[] args) {
        System.out.println(Decimal("111 "));
    }
}
