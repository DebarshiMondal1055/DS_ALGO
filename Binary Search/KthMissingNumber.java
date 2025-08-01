public class KthMissingNumber {
    public static int findMissing(int arr[],int k){
        int low=0;
        int high=arr.length-1;
        while(low<=high){
            int mid=(low+high)>>1;
            int missing=arr[mid]-(mid+1);
            if(missing<k) low=mid+1;
            else high=mid-1;
        }
        return low+k;
    }
    public static void main(String[] args) {
        int nums[]={2,3,4,7,11};
        System.out.println(findMissing(nums, 5));
    }
}
