class Solution {
    public List<String> generateParenthesis(int n) {
        ArrayList<String> list= new ArrayList<>();
        solve("",0,0,n,list);
        return list;
    }
    public void solve(String s,int open,int close,int n,ArrayList<String>list){
        if(s.length()==2*n){
            list.add(s);
            return;
        }
        if(open<n){
            solve(s+"(",open+1,close,n,list);
        }
        if(close<open){
            solve(s+")",open,close+1,n,list);
        }
        
    }
}