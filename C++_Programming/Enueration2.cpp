#include<iostream>
using namespace std;

enum Days
{
    Monday,
    Tuesday,
    Wednesday,
    Thursday,
    Friday,
    Saturday,
    Sunday
};

int main()
{
    enum Days today = Saturday; 

    cout<<today<<endl;  // 5

    return 0;
}