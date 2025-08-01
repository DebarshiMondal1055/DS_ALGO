#include<iostream>
#include<bits/stdc++.h>
using namespace std;
class Node{
    public:
    int x;
    Node* next;
    public:
    Node(int data1,Node* data2){
        this->x=data1;
        this->next=data2;
    }   
};
int main(){
     vector<int> arr={3,5,7,1,6};
     Node* y = new Node(arr[0],nullptr);
     cout<<y->x;
 
}