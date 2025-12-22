class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int[] e: edges){
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        boolean[] visited=new boolean[n];

        return dfs(source,destination,adj,visited);

    }

    private boolean dfs(int source,int destination,ArrayList<ArrayList<Integer>> adj,boolean[] visited){
        if(destination==source) return true;
        visited[source]=true;

        for(int neighbour:adj.get(source)){
            if(!visited[neighbour]){
                if(dfs(neighbour,destination,adj,visited)){
                    return true;
                }
            }
        }
        return false;
    }

}