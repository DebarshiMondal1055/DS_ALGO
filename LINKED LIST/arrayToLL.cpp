#include<iostream>
#include<bits/stdc++.h>
using namespace std;
class Node{
    public:
    int data;
    Node* next;
    public:
    Node(int data1,Node* next1){
        this->data=data1;
        this->next=next1;
    }
};
Node* convertArrToLL(vector<int> arr){
    Node* head=new Node(arr[0],nullptr);
    Node* mover=head;
    for(int i=1;i<arr.size();i++){
        Node* temp=new Node(arr[i],nullptr);    // creating temp object of the very next to mover
        mover->next=temp;    //Linking
        mover=temp;          //for moving the mover
    }
    return head;
}
// Length of Linked List
int lengthOfLL (Node* head){
    Node* temp=head;
    int count=0;
    while(temp!=nullptr){
        count++;
        temp=temp->next;
    }
    return count;
}
int searchLL(Node* head,int x){
    int flag=0;
    Node* temp=head;
    while(temp!=nullptr){
        if(temp->data==x){
        flag=1;
        break;
        }
        temp=temp->next;
    }
    return flag;
}
int main(){
    vector <int> arr={2,5,6,1};
    Node* head=convertArrToLL(arr);
    // traversing through Linked List
    Node* temp=head;
    while(temp!=nullptr){
        cout<<temp->data<<" ";
        temp=temp->next;
    }
    int count=lengthOfLL(head);
    int x;
    cout<<"Length of Linked List "<<count;
    cout<<"Enter an element to search";
    cin>>x;
    bool ans=searchLL(head,x);
    cout<<ans;
}