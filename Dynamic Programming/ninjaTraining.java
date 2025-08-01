import java.util.Arrays;

public class ninjaTraining {
    public static int f(int index,int prevTraining,int[][] points,int[][] dp){
        if(index>=points.length) return 0;
        if(dp[index][prevTraining]!=-1) return dp[index][prevTraining];
        int maxPoints=Integer.MIN_VALUE;
        for(int training=0;training<3;training++){
            if(training==prevTraining) continue;
            maxPoints=Math.max(maxPoints,points[index][training]+f(index+1,training,points,dp));
        }
        return dp[index][prevTraining]=maxPoints;
    }
    public static int maxPoints(int[][] points){
        int n=points.length;
        int dp[][]=new int[points.length][3];
        for(int it[]: dp){
            Arrays.fill(it,-1);
        }
        // for(int i=0;i<4;i++){
        //     for(int j=0;j<3;j++){
        //         if(i==j) continue;
        //         dp[n-1][i]=Math.max(points[n-1][j],dp[n-1][j]);
        //     }
        // }
        // for(int day=n-2;day>=0;day--){
        //     for(int last=0;last<4;last++){
        //         for(int task=0;task<3;task++){
        //             if(task==last)continue;
        //             dp[day][last]=Math.max(dp[day][last],points[day][task]+dp[day+1][last]);
        //         }
        //     }
        // }
        // int maxi=0;
        // for(int it:dp[0]){
        //     maxi=Math.max(maxi,it);
        // }
        // //int ans=f(0,3 ,points,dp); //memoization
        // return maxi;

        dp[0][0]=Math.max(points[0][1],points[0][2]);
        dp[0][1]=Math.max(points[0][0],points[0][2]);
        dp[0][2]=Math.max(points[0][1],points[0][0]);
        for(int day=1;day<n;day++){
            for(int last=0;last<3;last++){
                for(int task=0;task<3;task++){
                    if(last!=task)
                    dp[day][last]=Math.max(dp[day][last],points[day][task]+dp[day-1][task]);
                }
            }
        }
        int maxi=0;
        for(int it: dp[n-1]){
            maxi=Math.max(maxi,it);
        }
        return maxi;
    }
    public static void main(String[] args) {
        int points[][]={{10,50,1},{5,100,11}};
        System.out.println(maxPoints(points));        
    }
}
