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
        next-next1;
    }
};
Node* arrToLL(vector<int> arr){
    Node* head=new Node(arr[0],nullptr);
    Node* mover=head;
    for(int i=1;i<arr.size();i++){
        Node* temp=new Node(arr[i],nullptr);
        mover->next=temp;
        mover=temp;
    }
    return head;
}

Node* deleteHead(Node* head){
    Node* temp=head;
    head=head->next;
    delete(temp);
    return head;
}
int main(){
    vector<int> arr={3,6,5,1,2};
    Node* head=arrToLL(arr);
    head=deleteHead(head);
    cout<<head->data;
}