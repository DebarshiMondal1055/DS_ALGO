#include<iostream>
#include<bits/stdc++.h>
using namespace std;
class Node{
    public:
    int data;
    Node* next;
    public:
    Node(int data1,Node* next1){
        data=data1;
        next=next1;
    }
};
Node* arrToLL(vector<int> arr){
    Node* head=new Node(arr[0],nullptr);
    Node* mover= head;
    for(int i=1;i<arr.size();i++){
        Node* temp=new Node(arr[i],nullptr);
        mover->next=temp;
        mover=temp;
    }
    return head;
}
// Insert at the Head
Node* insertAtHead(Node* head,int k){
    Node* temp=new Node(k,head);
    head=temp;
    return head;
}
//Insert at Tail
Node* insertAtTail(Node* head,int k){
    if(head==nullptr)
    return new Node(k,nullptr);
    Node* temp=head;
    Node* prev=nullptr;
    while(temp!=nullptr){
        if(temp->next==nullptr){
        Node* Tail=new Node(k,nullptr);
        temp->next=Tail;
        }
        temp=temp->next;
    }
    return head;
}
// Insert at the Kth position
Node* insertAtKth(Node* head,int k,int n){
    if(head==nullptr){
    if(k==1)
    return new Node(n,nullptr);
    else
    return nullptr; 
    }
    if(k==1){
        Node* temp=new Node(n,head);
        return temp;
    }
    Node* temp=head;
    int count=0;
    while(temp!= nullptr){
        count++;
        if(count==k-1){
            Node* newNode=new Node(n,temp->next);
            temp->next=newNode;
            break;
        }
        temp=temp->next;
    }
    return head;
}
Node* insertAtValue(Node* head,int k,int n){
    if(head==nullptr)
    return nullptr;
    Node* temp=head;
    while(temp!=nullptr){
        if(temp->next->data==n){
            Node* newNode=new Node(n,temp->next);
            temp->next=newNode;
        }
        temp=temp->next;
    }
    return head;
}
void print(Node* head){
    Node* temp=head;
    while(temp!=nullptr){
        cout<<temp->data<<" ";
        temp=temp->next;
    }
}
int main(){
    vector<int> arr={3,1,5,8};
    Node* head=arrToLL(arr);
    
    //head=insertAtHead(head,3);
    //head=insertAtTail(head,1);
    //head=insertAtKth(head,3,10);
    head=insertAtValue(head,5,10);
    print(head);
} 