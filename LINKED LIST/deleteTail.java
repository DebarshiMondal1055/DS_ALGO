import java.util.*;
class Node{
    int data;
    Node next;
    Node(int data1,Node next1){
        data=data1;
        next=next1;
    }
};
public class deleteTail{
    public static Node convertArrToLL(int[] arr){
        Node head=new Node(arr[0],null);
        Node mover=head;
        for(int i=1;i<arr.length;i++){
            Node temp=new Node(arr[i],null); 
            mover.next=temp;   
            mover=temp;          
        }
        return head;
    }
    public static Node removetail(Node head){
        if(head==null || head.next==null)
        return null;
        Node temp=head;
        while(temp.next.next!=null){
            temp=temp.next;
        }
        temp.next=null;
        return head;
    }
    public static void print(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data+" ");
            temp=temp.next;
        }
        return;
    }
    public static void main(String args[]){
      int[] arr={3,6,8,9,1,0};
      Node head=convertArrToLL(arr);
      head=removetail(head);
      print(head);
   }
}