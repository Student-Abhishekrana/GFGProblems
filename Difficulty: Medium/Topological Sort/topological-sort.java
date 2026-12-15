class Solution {
    ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        // code here
        Stack<Integer> s =new Stack<>();
        boolean[] vis =new boolean[adj.size()];
        int v =adj.size();
        
        for(int i=0;i<v;i++){
            if(!vis[i]){
                dfs(adj,s,vis,i);
            }
        }
        
        ArrayList<Integer> res =new ArrayList<>();
        
        while(!s.isEmpty()){
            res.add(s.pop());
        }
        return res;
    }
    static void dfs(ArrayList<ArrayList<Integer>> adj,Stack<Integer> s, boolean[] vis,int curr){
        
        vis[curr]=true;
        
        for(int neighbour:adj.get(curr)){
            if(!vis[neighbour]){
                dfs(adj,s,vis,neighbour);
            }
        }
        s.push(curr);
        
    }
}