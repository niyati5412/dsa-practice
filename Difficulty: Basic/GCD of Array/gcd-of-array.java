class Solution {
    public int Gcd(int a,int b){
        while(b!=0){
          int temp=b;
          b=a%b;
          a=temp;
        
          }
          return a;
    }
    public int gcd(int n, int arr[]) {
       int ans =arr[0];
       for(int i=0;i<n;i++){
           ans= Gcd(ans,arr[i]);
       }
       return ans;
    }
    
}