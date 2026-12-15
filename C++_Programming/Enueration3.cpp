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
    enum Days input = Tuesday
    
    switch(input)
    {
        case Monday:
        cout<<"Today is monday\n";
        break;

        case Tuesday:
        cout<<"Today is Tuesday\n";
        break;

        case Wednesday:
        cout<<"Today is Wednesday\n";
        break;
    }

    return 0;
}