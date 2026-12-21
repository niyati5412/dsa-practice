class Solution {
    public void helperdfs(int node,ArrayList<ArrayList<Integer>> adj,ArrayList<Integer>res,boolean visited[]){
        
        visited[node]=true;
        res.add(node);
        
        for(int next:adj.get(node)){
            if(!visited[next]){
                helperdfs(next,adj,res,visited);
            }
        }
        
    }
    
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
      
       int V= adj.size();
       boolean visited[]= new boolean[V];
       ArrayList<Integer>res= new ArrayList<>();
       
       helperdfs(0,adj,res,visited);
       return res;
       
       
    }
}