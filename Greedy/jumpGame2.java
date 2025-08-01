public class jumpGame2 {
    public int minJumps(int nums[]){
        int left=0;
        int right=0;
        int jumps=0;
        while(right<nums.length-1){
            int farthest=0;
            for(int i=left;i<=right;i++){
                farthest=Math.max(farthest,i+nums[i]);
            }
            left=right+1;
            right=farthest;
            jumps++;
        }
        return  jumps;
    }    
    public static void main(String[] args) {
        
    }
}
