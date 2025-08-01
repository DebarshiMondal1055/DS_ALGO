#include<iostream>
using namespace std;
// template<class T>
// T maxArr(T arr[],int n){
//     T maxi=arr[0];
//     for(int i=1;i<n;i++)
//       maxi=max(maxi,arr[i]);
      
//     return maxi; 
// }
// int main(){
//     int a[]={3,6,1,10,5};
//     int maximum=maxArr<int>(a,5);
//     cout<<maximum;
// }

// template<class T,int n>
// void loop(T arr[]){
//     for(int i=0;i<n;i++){
//         cout<<arr[i];
//     }
//     return;
// }
// int  main(){
//     int a[]={2,3,4,5};
//     loop<int,10>(a);
// }



// template<int n, int x> 
// void loop(int y)
// {
// 	for(int i=1;i<=n;i++)
// 	cout<<y<<"  "<<x; 
// }

// int main()
// {
// 	loop<10,int>(5); 
	
// 	loop<5,double>(4.5); 
	
// 	loop<5,6>(7);
	
	
// }
// template<class T=int, int n=5>
// void mult(T x)
// {
// 	for(int i=1;i<=n;i++)
// 	{
// 		T res=x*n; 
// 		cout<<res<<"  "; 
// 	}
// 	cout<<"\n"; 
// }

// int main()
// {
// 	int x=2; 
	
// 	mult<>(3.5); 
	
// }




template<class T=int,int N=5>
void print(T a){
    for(int i=1;i<=N;++i){
        cout<<a<<endl;
    }
}


int main(){
print<4>(A);
print<double> (92.56);
print<int>(93);
print<>(94.56F);
print<int,4> (95);
print<double, 5> (96.05);
print<char,4>(97);
print<>(98);
}