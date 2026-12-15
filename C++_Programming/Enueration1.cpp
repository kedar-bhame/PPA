#include<iostream>
using namespace std;

enum status
{
    Dispatched= 100,
    Transit,
    Deliverd
};

int main()
{
    enum status obj = Transit;

    cout<<obj<<endl;

    return 0;
}