class Solution {
    public int findColoredRoot(int[][] edges, String colors) {
        int n=edges.length+1;
        List<Integer>[] adj = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }
        for (int[] edge : edges) {
            adj[edge[0]].add(edge[1]);
            adj[edge[1]].add(edge[0]);
        }
        for (int root = 0; root < n; root++) {
            if (isValidRoot(root, adj, colors, n)) {
                return root;
            }
        }

        return -1;
    }

    private boolean isValidRoot(int root, List<Integer>[] adj, String colors, int n) {
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{root, -1});
        
        boolean[] visited = new boolean[n];
        visited[root] = true;

        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int node = current[0];
            int parent = current[1];
            
            char current_color = colors.charAt(node);
            int childrenCount = 0;

            for (int neighbor : adj[node]) {
                if (neighbor == parent) continue; 
                
                childrenCount++;
                if (childrenCount > 2) {
                    return false;
                }

                char next_color = colors.charAt(neighbor);
                if (current_color == 'R' && next_color != 'B') return false;
                if (current_color == 'B' && next_color != 'W') return false;
                if (current_color == 'W' && next_color != 'R') return false;

                visited[neighbor] = true;
                queue.offer(new int[]{neighbor, node});
            }
        }
        
        return true;
    }
}
