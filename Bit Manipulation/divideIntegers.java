import java.util.*;
public class divideIntegers {
    public static int divide(int dividend,int divisor){
        if(divisor==dividend) return 1;
        int sign=((dividend<0 && divisor>0)||(dividend<0 && divisor>0))?-1:1;
        long n=Math.abs(dividend);
        long d=Math.abs(divisor);
        long sum=0;
        while(n>=d){
            long pow=0;
            while((d<<pow+1)<=n){
                pow++;
            }
            sum+=(1<<pow);
            n=n-(d<<pow);
        }
        if(sign==1) return (int)sum;
        else return (int)(-1*sum);
     }
    public static void main(String[] args) {
        System.out.println(divide(22,3));
    }
}
