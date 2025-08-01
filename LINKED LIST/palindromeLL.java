import java.util.*;
class Node{
    int data;
    Node next;
    Node(int data1,Node next1){
        data=data1;
        next=next1;
    }
};
public class palindromeLL {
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
    public static Node reverseList(Node head) {
       Node current=head;
       Node last=null;
       while(current!=null){
        Node front=current.next;
        current.next=last;
        last=current;
        current=front;
       } 
       return last;
    }
    public static boolean isPalindorme(Node head){
        if(head==null || head.next!=null)
        return true;
        Node fast=head;
        Node slow=head;
        while(fast.next!=null && fast.next.next!=null){
            fast=fast.next.next;
            slow=slow.next;
        }
        Node newHead=reverseList(slow.next);
        Node first=head;
        Node second=newHead;
        while(second!=null){
            if(first.data!=second.data){
                reverseList(newHead);
                return false;
            }
            first=first.next;
            second=second.next;
        }
        reverseList(newHead);
        return true;
    }
    public static Node addOne(Node head){
        Node newHead=reverseList(head);
        Node add=new Node((newHead.data+1)%10,null);
        int carry=(newHead.data+1)/10;
        Node mover=add;
        Node temp=newHead.next;
        while(temp!=null){
            Node val=new Node((temp.data+carry)%10,null);
            carry=(temp.data+carry)/10;
            mover.next=val;
            temp=temp.next;
            mover=val;
        }
        if(carry==1){
            Node last=new Node(carry,null);
            mover.next=last;
        }
        return reverseList(add);
    }
    public static Node deleteMiddle(Node head){
        if(head.next==null)
        return head;
        Node slow=head;
        Node fast=head;
        Node prev=null;
        while(fast!=null && fast.next!=null){
            fast=fast.next.next;
            prev=slow;
            slow=slow.next;
        }
        prev.next=slow.next;
        return head;
    }
    public static void print(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
    public static void main(String[] args) {
        int arr[]={2,1};
        Node head=convert2LL(arr);
        head=deleteMiddle(head);
        print(head); 
    }
}
