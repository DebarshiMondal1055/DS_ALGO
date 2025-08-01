public class nCr {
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
    public static int findNCR(int n,int r){
        int N=1_000_000;
        long fact[]=new long[N];
        long p=1;
        fact[0]=1;
        for(int i=1;i<N;i++){
            p=(p*i)%MOD;
            fact[i]=p;
        }
        long ans=fact[n];
        long denominator=(1L*fact[r]*fact[n-r])%MOD;
        ans=(ans*findPower(denominator,MOD-2))%MOD; 
        return (int)ans;   

    }
    public static void main(String[] args) {
        System.out.println(findNCR(5,2));
    }
}
