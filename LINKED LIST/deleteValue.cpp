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
Node* arrayToLL(vector<int> arr){
    Node* head=new Node(arr[0],nullptr);
    Node* mover=head;
    for(int i=1;i<arr.size();i++){
        Node* temp=new Node(arr[i],nullptr);
        mover->next=temp;
        mover=temp;
    }
    return head;
}
Node* deleteValue(Node* head,int k){
    if(head==nullptr)
    return nullptr;
    if(head->data==k){
        Node* temp=head;
        head=head->next;
        free(temp);
        return head;
    }
    Node* temp=head;
    Node* prev=nullptr;
    while(temp!=nullptr){
        if(temp->data==k){
            prev->next=prev->next->next;
            free(temp);
            temp=prev->next;
            continue;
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
    vector<int> arr={1,3,4,5,2,3,1};
    Node* head=arrayToLL(arr);
    head=deleteValue(head,3);
    print(head);
}
