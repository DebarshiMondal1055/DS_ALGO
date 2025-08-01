import java.util.*;
class Node{
    int data;
    Node next;
    Node(int data1,Node next1){
        data=data1;
        next=next1;
    }
};
public class deleteHead {
    public static Node arrToLL(int[] arr){
       Node head=new Node(arr[0],null);
       Node mover=head;
       for(int i=1;i<arr.length;i++){
          Node temp=new Node(arr[i],null);
          mover.next=temp;
          mover=temp;
       }
       return head;
    } 
    public static Node removeHead(Node head){
        Node temp= head;
        head=head.next;
        return head;
    }
    public static void main(String[] args) {
       int[] arr={3,1,7,8,7,9};
       Node head=arrToLL(arr);
       head=removeHead(head);
       System.out.println(head.data); 
  }  
}
