import java.util.*;
class Pair{
    int distance;
    int index;
    Pair(int distance,int index){
        this.distance=distance;
        this.index=index;
    }
}
public class gasStations {
    public static int minGap(int[] stations,int k){
        int howMany[]=new int[stations.length-1];
        PriorityQueue<Pair> pq=new PriorityQueue<>((x,y)-> x.distance-y.distance);
        for(int i=0;i<stations.length-1;i++){
            int sectionLength=(stations[i+1]-stations[i])/(howMany[i]+1);
            pq.add(new Pair(sectionLength,i));
        }
        for(int i=0;i<k;i++){
            int reqIndex=pq.poll().index;
            howMany[reqIndex]++;
            int sectionLength=(stations[reqIndex+1]-stations[reqIndex])/(howMany[reqIndex]+1);
            pq.add(new Pair(sectionLength,reqIndex));
        }
        return pq.peek();
    }
    public static void main(String[] args) {
        int stations[]={1,13,17,23};
        System.out.println(minGap(stations, 5));
    }
}   
