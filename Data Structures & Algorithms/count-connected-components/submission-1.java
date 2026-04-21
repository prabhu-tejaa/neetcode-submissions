class Solution {
    public int countComponents(int n, int[][] edges) {
        Map<Integer, List<Integer>> adj = buildAdjMap(n, edges);
        return countGroups(n, adj);
    }

    private Map<Integer, List<Integer>> buildAdjMap(int n, int[][] edges) {
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for(int i = 0; i < n; i++){
            adj.put(i, new ArrayList<>());
        }

        for(int[] edge : edges){
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }
        return adj;
    }

    private int countGroups(int n, Map<Integer, List<Integer>> adj){
        boolean[] visited = new boolean[n];
        int count = 0;
        for(int i = 0; i < n; i++){
            if(!visited[i]){
                count++;
                dfs(i, adj, visited);
            }
        }
        return count;
    }

    private void dfs(int curr, Map<Integer, List<Integer>> adj, boolean[] visited){
        visited[curr] = true;
        for(int neighbour:adj.get(curr)){
            if(!visited[neighbour]){
                dfs(neighbour, adj, visited);
            }
        }
    }

}
