#include<iostream>
using namespace std;

class Demo
{
    public:
        int i,j;

        Demo(int a, int b)
        {
            i = a;
            j = b;
        }

        friend Demo operator + (Demo &A, Demo &B);
};

Demo operator + (Demo &A, Demo &B)
{
    return Demo(A.i + B.j, A.j + B.i);
}
int main()
{
    Demo obj1(10,20);
    Demo obj2(11,21);
    Demo obj3(0,0);

    obj3 = obj1 + obj2;     // Error

    cout<<obj3.i<<endl;
    cout<<obj3.j<<endl;

    

    return 0;
}
