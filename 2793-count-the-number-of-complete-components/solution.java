class Solution {
    public int countCompleteComponents(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }
        boolean[] visited = new boolean[n];
        int componentscount=0;
        for(int i=0;i<n;i++){
            if(!visited[i]){
                List<Integer> component=new ArrayList<>();
                dfs(i,adj,visited,component);
                int numnode=component.size();
                boolean iscomplete=true;
                for(int node:component){
                    if(adj.get(node).size()!=numnode-1){
                        iscomplete=false;
                        break;
                    }
                }
                if(iscomplete){
                    componentscount++;
                }
            }
        }
        return componentscount;
    }
    public void dfs(int node,List<List<Integer>> adj,boolean[] visited,List<Integer> component ){
        visited[node]=true;
        component.add(node);
        for(int nbr:adj.get(node)){
            if(!visited[nbr]){
                dfs(nbr,adj,visited,component);

            }
        }
    }
}
