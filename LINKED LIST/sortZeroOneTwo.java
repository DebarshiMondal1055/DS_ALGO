import java.util.*;
class Node{
    int data;
    Node next;
    Node(int data1,Node next1){
        data=data1;
        next=next1;
    }
};
public class sortZeroOneTwo {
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
    public static Node sort(Node head){
        if(head==null || head.next==null)
        return head;
        Node temp=head;
        Node zeroHead=new Node(-1,null);
        Node zero=zeroHead;
        Node oneHead=new Node(-1,null); 
        Node one=oneHead;
        Node twoHead=new Node(-1,null);
        Node two=twoHead;
        int countZero=0,countOne=0,countTwo=0;
        while(temp!=null){
            if(temp.data==0){
                zero.next=temp;
                zero=temp;
                countZero++;
            }
            if(temp.data==1){
                one.next=temp;
                one=temp;
                countOne++;
            }
            if(temp.data==2){
                two.next=temp;
                two=temp;
                countTwo++;
            }
            temp=temp.next;
        } 
        zero.next=(oneHead.next!=null)?oneHead.next:twoHead.next;
        one.next=twoHead.next;
        two.next=null;
        return zeroHead.next;
    }
    public static void print(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
    public static void main(String[] args) {
        int arr[]={1,0,1,2,0,2,1};
        Node head=convert2LL(arr);
        head=sort(head);
        print(head);
    }    
}
