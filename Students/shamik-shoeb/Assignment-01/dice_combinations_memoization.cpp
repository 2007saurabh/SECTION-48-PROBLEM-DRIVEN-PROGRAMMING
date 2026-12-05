#include <bits/stdc++.h>
using namespace std;

long long dp[1000005];
long long mod=1000000007;

long long fun(int n) {
    if(n<0) {
        return 0;
    }

    if(dp[n]!=-1) {
        return dp[n];
    }

    if(n==0||n==1){
        dp[n]=1;
        return 1;
    }

    dp[n]=(fun(n-1)+fun(n-2)+fun(n-3)+fun(n-4)+fun(n-5)+fun(n-6))%mod;
    return dp[n];
}

int main() {
    int input;
    cin >> input;
    memset(dp, -1, sizeof(dp));
    cout << fun(input);
    return 0;
}