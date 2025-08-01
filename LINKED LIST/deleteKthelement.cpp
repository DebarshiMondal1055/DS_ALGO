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
        Node* temp=new Node(arr[i],nullptr);    
        mover->next=temp;    
        mover=temp;          
    }
    return head;
}
Node* removeKth(Node* head,int k){
    if(head==nullptr)
    return nullptr;
    if(k==1){
        Node* temp=head;
        head=head->next;
        free(temp);
        return head;
    }
    Node* temp=head;
    Node* prev=nullptr;
    int count=0;
    while(temp!=nullptr){
        count++;
        if(count==k){
            prev->next=prev->next->next;
            free(temp);
            break;
        }
        prev=temp;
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
    vector<int> arr={1,3,9,3};
    Node* head=convertArrToLL(arr);
    head=removeKth(head,3);
    print(head);
}