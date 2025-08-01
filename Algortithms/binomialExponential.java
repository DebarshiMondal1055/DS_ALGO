public class binomialExponential {
    public static int MOD=1_000_000_007;
    public static long findPower(long a,long b){
        long pow=1;
        while(b>0){
            if((b&1)==1){
                pow=(pow*a*1L)%MOD;
            }
            a=(a*a*1L)%MOD;
            b=b>>1;
        }
        return pow;
    }
    public static void main(String[] args) {
        System.out.println(findPower(2, 3));
    }   
}
