#include<bits/stdc++.h>
using namespace std;

int dp[1000001];
int fun(int n){
    dp[0]=0;
    for(int i=1;i<=n;i++){
        int temp=i;
        int ans=INT_MAX;
        while(temp>0){
            int digit=temp%10;
            temp=temp/10;
            if(digit!=0){
                ans=min(ans,1+dp[i-digit]);
            }
        }
        dp[i]=ans;
    }
    return dp[n];
}
int main(){
    int n;
    cin>>n;

    cout<<fun(n);
    return 0;
}