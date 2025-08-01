import java.util.*;
class Node{
    int data;
    Node next;
    Node(int data1,Node next1){
        data=data1;
        next=next1;
    }
};
public class arrayToLLjava {
   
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
    public static int lengthOfLL(Node head){
        Node temp=head;
        int count=0;
        while(temp!=null){
            count++;
            temp=temp.next;
        }
        return count;
    }
    public static void main(String[] args) {
        int[] arr={2,5,4,1};
        Node head=convert2LL(arr);
        System.out.println(lengthOfLL(head));
    }
}
