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
Node* convertArrToLL(vector<int> arr){
    Node* head=new Node(arr[0],nullptr);
    Node* mover=head;
    for(int i=1;i<arr.size();i++){
        Node* temp=new Node(arr[i],nullptr); 
        mover->next=temp;   
        mover=temp;          
    }
    return head;
}
Node* removetail(Node* head){
    if(head==nullptr || head->next==nullptr)
    return nullptr;
    Node* temp=head;
    while(temp->next->next!=nullptr){
        temp=temp->next;
    }
    delete(temp->next);
    temp->next=nullptr;
    return head;
}
void print(Node* head){
    Node* temp=head;
    while(temp!=nullptr){
        cout<<temp->data<<" ";
        temp=temp->next;
    }
    return;
}
int main(){
    vector<int> arr={4,6,5,1,8,9};
    Node* head=convertArrToLL(arr);
    head=removetail(head);
    print(head);
}