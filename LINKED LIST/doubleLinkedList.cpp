#include<iostream>
#include<bits/stdc++.h>
using namespace std;
class Node{
    public:
    int data;
    Node* next;
    Node* back;
    public:
    Node(int data1,Node* next1,Node* back1){
        data=data1;
        next=next1;
        back=back1;
    }
};
Node* arrToDLL(vector<int> arr){
    Node* head=new Node(arr[0],nullptr,nullptr);
    Node* prev=head;
    for(int i=1;i<arr.size();i++){
        Node* temp=new Node(arr[i],nullptr,prev);
        prev->next=temp;
        temp->back=prev;
        prev=temp;
    }
    return head;
}
Node* deleteHead(Node* head){
     if(head==nullptr || head->next==nullptr){
        return nullptr;
     }
     Node* prev=head;
     head=head->next;
     head->back=nullptr;
     prev->next=nullptr;
     free(prev);
     return head;
}
Node* deleteTail(Node* head){
    if(head==nullptr || head->next==nullptr)
    return nullptr;
    Node* temp=head;
    while(temp->next!=nullptr){
        temp=temp->next;
    }
    Node* prev=temp->back;
    temp->back=nullptr;
    prev->next=nullptr;
    return head;
}
Node* deleteKth(Node* head,int k){
    if(head==nullptr)
    return nullptr;
    Node* temp=head;
    int count=0;
    while(temp!=nullptr){
        count++;
        if(count==k){
            break;
        }
        temp=temp->next;
    }
    Node* prev=temp->back;
    Node* front=temp->next;
    if(prev==nullptr && front== nullptr)
    return nullptr;
    else if(prev==nullptr)
    return deleteHead(head);
    else if(front==nullptr)
    return deleteTail(head);
    else{
        prev->next=front;
        front->back=prev;
        temp->back=nullptr;
        temp->next=nullptr;
        free(temp);
    }
    return head;
}

void deleteNode(Node* temp){
    Node* prev=temp->back;
    Node* front=temp->next;
    if(front==nullptr){
        prev->next=nullptr;
        temp->back=nullptr;
        free(temp);
    }
    prev->next=front;
    front->back=prev;
    temp->back=nullptr;
    temp->next=nullptr;
    free(temp);
}
Node* insertHead(Node* head,int val){
    Node* temp=new Node(val,head,nullptr);
    head->back=temp;
    head=temp;
    return head;
}
Node* insertTail(Node* head,int val){
    Node* temp=head;
    while (temp->next!=nullptr)
    {
        temp=temp->next;
    }
    Node* prev=temp->back;
    if(prev==nullptr)
    return insertHead(head,val);
    Node* newNode= new Node(val,temp,prev);
    temp->back=newNode;
    prev->next=newNode;
    return head;
}
Node* insertAtKth(Node* head,int val,int k){
    if(k==1 || head==nullptr)
    return insertHead(head,val);
    Node* temp=head;
    int count=0;
    while(temp!=nullptr){
        count++;
        if(count==k)
        break;
        temp=temp->next;
    }
    Node* prev=temp->back;
    Node* newNode=new Node(val,temp,prev);
    prev->next=newNode;
    temp->back=newNode;
    return head;
}
void insertNode(Node* node,int val){
    
    Node* prev=node->back;
    Node* newNode=new Node(val,node,prev);
    prev->next=newNode;
    node->back=newNode;
    return;
}

void findPairs(Node* head,int sum){
    if(head==nullptr || head->next==nullptr)
    return;
    Node* temp=head;
    while(temp!=nullptr){
        Node* temp2=temp->next;
        while(temp2!=nullptr){
            if(temp->data+temp2->data==sum){
              cout<<temp->data<<" "<<temp2->data<<endl;
            }
            temp2=temp2->next;
        }
        temp=temp->next;
    }
    return;
}

void print(Node* head){
    Node* temp=head;
    while(temp!=nullptr){
        cout<<temp->data<<" ";
        temp=temp->next;
    }
}
int main(){
    vector<int> arr={1,2,3,4,9};
    Node* head=arrToDLL(arr);
    findPairs(head,10);
    print(head);
}