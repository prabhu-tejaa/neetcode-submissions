class Solution {
    public int countComponents(int n, int[][] edges) {
        Map<Integer, List<Integer>> adjMap = buildAdjMap(n, edges);
        return groupCount(n, adjMap);
    }

    private Map<Integer, List<Integer>> buildAdjMap(int n, int[][] edges){
        Map<Integer, List<Integer>> adjMap = new HashMap<>();

        for(int i = 0; i < n; i++){
            adjMap.put(i, new ArrayList<>());
        }

        for(int[] edge : edges){
            adjMap.get(edge[0]).add(edge[1]);
            adjMap.get(edge[1]).add(edge[0]);
        }

        return adjMap;
    }

    private int groupCount(int n, Map<Integer, List<Integer>> adjMap){
        boolean[] visited = new boolean[n];
        int count = 0;
        for(int i = 0; i < n; i++){
            if(!visited[i]){
                count++;
                dfs(i, visited, adjMap);
            }
        }
        return count;
    }

    private void dfs(int currentNode, boolean[] visited, Map<Integer, List<Integer>> adjMap){
        visited[currentNode] = true;

            for(int neighbour : adjMap.get(currentNode)){
                if(!visited[neighbour]){
                    dfs(neighbour, visited, adjMap);
                }
            }
    }
}
