#include<stdio.h>

int main()
{
    int no = 266;
    char * p = NULL;

    p = (char*)&no;
    p++;
    printf("%d\n",*p);
//  11111111 00001010 00000000 00000000
// hence it is little endian 
    return 0;
}