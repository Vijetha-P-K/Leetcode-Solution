class Solution {
    public int findColoredRoot(int[][] edges, String colors) {
        int n = colors.length();
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        
        int[] degree = new int[n];
        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
            degree[edge[0]]++;
            degree[edge[1]]++;
        }
        
        for (int i = 0; i < n; i++) {
            if (degree[i] <= 2) {
                if (isValidRoot(i, adj, colors, n)) {
                    return i;
                }
            }
        }
        return -1;
    }
    private boolean isValidRoot(int root, List<List<Integer>> adj, String colors, int n) {
        char[][] patterns = {
            {'R', 'B', 'W'},
            {'B', 'W', 'R'},
            {'W', 'R', 'B'}
        };
        
        for (int p = 0; p < 3; p++) {
            if (colors.charAt(root) != patterns[p][0]) continue;
            
            if (checkTree(root, adj, colors, patterns[p])) {
                return true;
            }
        }
        
        return false;
    }
    
    private boolean checkTree(int root, List<List<Integer>> adj, String colors, char[] pattern) {
        Queue<int[]> queue = new LinkedList<>();
        boolean[] visited = new boolean[colors.length()];
        queue.offer(new int[]{root, 0});
        visited[root] = true;
        
        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int u = curr[0];
            int d = curr[1];
            
            char expectedColor = pattern[d % 3];
            if (colors.charAt(u) != expectedColor) {
                return false;
            }
            
            int childrenCount = 0;
            for (int v : adj.get(u)) {
                if (!visited[v]) {
                    childrenCount++;
                    if (childrenCount > 2) return false; 
                    visited[v] = true;
                    queue.offer(new int[]{v, d + 1});
                }
            }
        }
        return true;
    }
}