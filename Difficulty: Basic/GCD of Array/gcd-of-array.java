class Solution {
    
    public static int gcdnew(int a,int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
        
    }
    public int gcd(int arr[]) {
        int ans =arr[0];
        for(int i=1;i<arr.length;i++){
            ans= gcdnew(ans,arr[i]);
        }
        return ans;
        
    }
}