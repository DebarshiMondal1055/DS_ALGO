import java.util.*;
class Node{
    int data;
    Node next;
    Node(int data1,Node next1){
        data=data1;
        next=next1;
    }
};
public class middleNode {
    public static Node convert2LL(int[] arr){
        Node head=new Node(arr[0],null);
        Node mover=head;
        for(int i=1;i<arr.length;i++){
            Node temp=new Node(arr[i],null);
            mover.next=temp;
            mover=temp;
        }   
        return head;
    }
    
    public static Node middle(Node head){
        if(head==null || head.next==null)
        return head;
        Node slow=head;
        Node fast=head;
        while(fast.next!=null && fast!=null){
            fast=fast.next.next;
            slow=slow.next;
        }
        return slow;
    }
    public static void print(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        Node head=convert2LL(arr);
        Node mid=middle(head);
        System.out.println(mid.data);
    }
}
