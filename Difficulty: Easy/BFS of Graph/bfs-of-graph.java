class Solution {
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        int V= adj.size();
        Queue<Integer> q= new LinkedList<>();
        ArrayList<Integer>res= new ArrayList<>();
        boolean visited[] = new boolean[V];
         q.add(0);
         visited[0]=true;
         while(!q.isEmpty()){
             int node = q.poll();
             res.add(node);
             for(int next: adj.get(node)){
                 if(!visited[next]){
                     visited[next]=true;
                     q.add(next);
                 }
                 
             }
             
         }
        
        return res;
        
      
    }
}