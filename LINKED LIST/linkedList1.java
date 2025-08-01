import java.util.*;
class Node{
    int data;
    Node next;
    Node(int data1,Node next1){
        data=data1;
        next=next1;
    }
};
public class linkedList1 {
    
    public static void main(String[] args) {
      int[] arr={3,6,5,1};
      Node y=new Node(arr[0],null);
      System.out.println(y.data);  
    }
}
