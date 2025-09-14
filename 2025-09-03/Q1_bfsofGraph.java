class Solution {
    // Function to return Breadth First Search Traversal of given graph.
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        ArrayList<Integer> ans=new ArrayList<>();
        boolean[] visited=new boolean[adj.size()];
        Queue<Integer> q=new LinkedList<>();
        q.offer(0);
        visited[0]=true;
        while(!q.isEmpty()){
            int node = q.poll();
            ans.add(node);
            for(int a: adj.get(node)){
                if(!visited[a]){
                    visited[a]=true;
                    q.offer(a);
                }
            }
        }
        return ans;
    }
}