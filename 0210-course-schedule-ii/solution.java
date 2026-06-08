class Solution {
    public int[] findOrder(int V, int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
		for (int i = 0; i < V; i++) {
			adj.add(new ArrayList<>());
		}
		
		int[] indegree = new int[V];
		for (int[] edge : edges) {
			int u = edge[0];
			int v = edge[1];
			adj.get(v).add(u);
			indegree[u]++;
		}
		Queue<Integer> q = new LinkedList<>();
		for (int i = 0; i < V; i++) {
			if (indegree[i] == 0) {
				q.offer(i);
			}
		}
		
		int[] ans = new int[V];
		
		int count = 0;
		while (!q.isEmpty()) {
			int node = q.poll();
			ans[count]=node;
			count++;
			for (int nbr:adj.get(node)) {
				indegree[nbr]--;
				if (indegree[nbr] == 0) {
					q.offer(nbr);
				}
			}
		}
		if(count==V){
            return ans;
        }
        else{
            return new int[0];
        }
    }
}
