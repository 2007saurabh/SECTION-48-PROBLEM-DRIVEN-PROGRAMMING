#include<bits/stdc++.h>
using namespace std;

int dp[1000001];

int fun(int n){
    if(n==0) return 0;

    if(dp[n]!=-1) return dp[n];

    int temp=n;
    int ans=INT_MAX;

    while(temp>0){
        int digit=temp%10;
        temp=temp/10;
        ans=min(ans,1+fun(n-digit));
    }
    return dp[n]=ans;
}

int main(){
    int n;
    cin>>n;
    memset(dp,-1,sizeof(dp));
    cout<<fun(n);
    return 0;
}