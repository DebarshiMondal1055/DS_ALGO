public class allocateBooks {
    public static boolean canAllocate(int[] books,int students,int maxPages){
        int studentCount=1;
        int allocated=books[0];
        for(int i=1;i<books.length;i++){
            if(allocated+books[i]>maxPages){
                studentCount++;
                allocated=books[i];
            }
            else allocated+=books[i];
        }
        return (studentCount<=students)?true:false;
    }
    public static int minAllocations(int[] books,int students){
        int max=Integer.MIN_VALUE;
        int sum=0;
        for(int it: books){
            sum+=it;
            max=Math.max(max,it);
        }
        int low=max;
        int high=sum;
        while(low<=high){
            int mid=(low+high)/2;
            if(canAllocate(books,students,mid)) high=mid-1;
            else low=mid+1;
        }
        return low;
    }
    public static void main(String[] args) {
        int[] books={25,46,28,49,24};
        System.out.println(minAllocations(books, 4));        
    }
}
