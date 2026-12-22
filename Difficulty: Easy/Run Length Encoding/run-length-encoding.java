class Solution {
    public static String encode(String s) {
        // code here
        
        
        StringBuilder  ans =new StringBuilder();
        int count=1;
        for(int i=0;i<s.length()-1;i++){
            if(s.charAt(i)==s.charAt(i+1)){
                count++;
                
            }
            else{
                ans.append(s.charAt(i));
                ans.append(count);
                count=1;
            }
        }
         ans.append(s.charAt(s.length()-1)) ;
            ans.append(count);
        
        return ans.toString();
        
    }
}