#include <bits/stdc++.h>
using namespace std;

long long dp[1000005];
long long mod=1000000007;

long long fun(int n) {

    dp[0]=1;
    dp[1]=1;

    for(int i=2;i<=n;i++) {

        dp[i]=(dp[i-1]+dp[i-2]+dp[i-3]+dp[i-4]+dp[i-5]+dp[i-6])%mod;
    }

    return dp[n];
}

int main() {
    int input;
    cin >> input;

    cout << fun(input);

    return 0;
}