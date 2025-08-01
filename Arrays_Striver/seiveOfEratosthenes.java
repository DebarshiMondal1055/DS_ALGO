import java.util.*;
public class seiveOfEratosthenes {
    public static List<Integer> findPrimes(int n){
        int prime[]=new int[n+1];
        Arrays.fill(prime, 1);
        for(int i=2;i*i<=n;i++){
            if(prime[i]==1){
                for(int j=i*i;j<=n;j+=i){
                    prime[j]=0;
                }
            }
        }
        ArrayList<Integer> list=new ArrayList<Integer>();
        for(int i=2;i<=n;i++){
            if(prime[i]==1) list.add(i);
        }
        return list;
    }
    public static void main(String[] args) {
        System.out.println(findPrimes(20));
    }
}
