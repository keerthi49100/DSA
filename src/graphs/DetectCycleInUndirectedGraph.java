package graphs;

import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;

public class DetectCycleInUndirectedGraph {

    public boolean dfsRecursion(List<List<Integer>> adj, boolean[] visited, int source, int parent){
        visited[source] = true;
        for(int neighbor : adj.get(source)){
            if(!visited[neighbor]){
                if(dfsRecursion(adj,visited,neighbor,source)){return true;}
                else if(neighbor != parent){return true;}
            }
        }
        return false;
    }

    public boolean dfs(List<List<Integer>> adj){
        boolean[] visited = new boolean[adj.size()];
        for(int i = 0; i < visited.length; i++){
            if(!visited[i]) {
                if (dfsRecursion(adj, visited, i, -1)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean bfs(List<List<Integer>> adj, boolean[] visited, int source){
        Queue<int[]> q = new ArrayDeque<>();
        visited[source] = true;
        q.offer(new int[]{source,-1});
        while(!q.isEmpty()){
            int node = q.peek()[0];
            int parent = q.peek()[1];
            q.poll();
            for(int neighbor : adj.get(node)){
                if(!visited[neighbor]){
                    visited[neighbor] = true;
                    q.offer(new int[]{neighbor,node});
                }else if(parent != neighbor){
                    return true;
                }
            }
        }
        return false;
    }

    public boolean bfs(List<List<Integer>> adj){
        boolean[] visited = new boolean[adj.size()];
        for(int i = 0; i < visited.length; i++){
            if(bfs(adj,visited,i)){
                return true;
            }
        }
        return false;
    }
}
