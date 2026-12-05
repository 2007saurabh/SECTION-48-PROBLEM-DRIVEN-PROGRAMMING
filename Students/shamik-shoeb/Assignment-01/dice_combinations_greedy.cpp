#include <bits/stdc++.h>
using namespace std;

int main() {
    int n;
    cin >> n;

    int count=0;

    while(n>0){
        if(n>=6) {
            n=n-6;
        }
        else if(n>=5) {
            n=n-5;
        }
        else if(n>=4) {
            n=n-4;
        }
        else if(n>=3) {
            n=n-3;
        }
        else if(n>=2) {
            n=n-2;
        }
        else {
            n=n-1;
        }
        count++;
    }

    cout << count;
    return 0;
}