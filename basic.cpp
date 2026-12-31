#include<iostream>
#include<fstream>
using namespace std;

class Marks
{
public:
   int sum(int a,int b)
   {
       return a+b;
   }
};

class Result:public Marks
{
public:
   void display(int t)
   {
      cout<<"Total="<<t<<endl;
      cout<<"Average="<<t/5.0<<endl;
      
      if(t/5.0>=40)
         cout<<"Pass"<<endl;
      else
         cout<<"Fail"<<endl;
    }
};

int main()
{
   int a[5],i,t=0;
   Result r;
   
   ofstream f("marks.txt");
   
   for(i=0;i<5;i++)
   {
      cin>>a[i];
      t=r.sum(t,a[i]);
      f<<a[i]<<endl;
   }
   
   f.close();
   
   try
   {
      if(t<0)
         throw "Invalid total";
      r.display(t);
   }
   catch(const char *msg)
   {
      cout<<msg<<endl;
   }
   
   ifstream f1("marks.txt");
   
   while(f1>>i)
      cout<<i<<endl;
      
   f1.close();
   
   return 0;
}
