class Solution {
  ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
    // code here
    int n = adj.size();
    int[] indegree = new int[n];

    for (int i = 0; i < n; i++) {
      for (int conn : adj.get(i)) {
        indegree[conn]++;
      }
    }

    Queue<Integer> q = new LinkedList<>();

    for (int i = 0; i < n; i++) {
      if (indegree[i] == 0) {
        q.add(i);
      }
    }

    ArrayList<Integer> res = new ArrayList<>();
    
    while (!q.isEmpty()) {
      int curr = q.poll();
     res.add(curr);
      for (int neighbour : adj.get(curr)) {
        indegree[neighbour]--;
        if (indegree[neighbour] == 0) {
          q.add(neighbour);
        }
      }
      
    }
    return res;
  }
}