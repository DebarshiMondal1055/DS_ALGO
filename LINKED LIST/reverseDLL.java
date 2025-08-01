import java.util.*;
class Node{
    int data;
    Node next;
    Node back;
    Node(int data1,Node next1,Node back1){
        data=data1;
        next=next1;
        back=back1;
    }
};
public class reverseDLL {
    public static Node arrToDLL(int[] arr){
        Node head=new Node(arr[0],null,null);
        Node prev=head;
        for(int i=1;i<arr.length;i++){
            Node temp=new Node(arr[i],null,prev);
            prev.next=temp;
            temp.back=prev;
            prev=temp;
        }
        return head;
    }

    public static Node reverse(Node head){
        Node mover=head;
        Node temp=null;
        while(mover!=null){
            temp=mover.next;
            mover.next=mover.back;
            mover.back=temp;
            mover=mover.back;
        }
        return mover.next;
    }

    public static void print(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data+" ");
            temp=temp.next;
        }
    }

    public static void main(String[] args) {
       int[] arr={10,4,10,10,6,10};
       Node head=arrToDLL(arr);
       print(head); 
    }
}
