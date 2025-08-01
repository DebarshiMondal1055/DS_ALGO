
public class Candy {
    public int minCandies(int[] ratings){
        int i=1;
        int sum=1;
        int n=ratings.length;
        while(i<n){
            while(i<n && ratings[i]==ratings[i-1]){
                sum++;
                i++;
            }
            int peak=1;
            while(i<n && ratings[i]>ratings[i-1]){
                peak++;
                sum+=peak;
                i++;
            }
            int down=0;
            while(i<n && ratings[i]<ratings[i-1]){
                down++;
                sum+=down;
                i++;
            }
            if(down>peak)sum+=(down-peak);
        }
        return sum;
    }
    public static void main(String[] args) {
        
    }
}
