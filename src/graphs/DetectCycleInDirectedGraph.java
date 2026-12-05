package graphs;

import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;

public class DetectCycleInDirectedGraph {
    public boolean khansAlgorithmBFS(List<List<Integer>> adj){
        int[] indegree = buildInDegree(adj);
        Queue<Integer> q = new ArrayDeque<>();
        for(int i = 0; i < indegree.length; i++){
            if(indegree[i] == 0){
                q.offer(i);
            }
        }
        int count = 0;
        while(!q.isEmpty()){
            int node = q.poll();
            count++;
            for(int neighbor : adj.get(node)){
                indegree[neighbor]--;
                if(indegree[neighbor] == 0){
                    q.offer(neighbor);
                }
            }
        }
        return count == indegree.length;
    }
    public int[] buildInDegree(List<List<Integer>> adj){
        int[] indegree = new int[adj.size()];
        for(int i = 0; i < adj.size(); i++){
            for(int vertex : adj.get(i)){
                indegree[vertex]++;
            }
        }
        return indegree;
    }
    public boolean dfs(List<List<Integer>> adj){
        boolean[] visited = new boolean[adj.size()];
        boolean[] recStack = new boolean[adj.size()];
        for(int i = 0; i < visited.length; i++){
            if(!visited[i]){
                if(dfsRec(adj,visited,recStack,i)){
                    return true;
                }
            }
        }
        return false;
    }
    public boolean dfsRec(List<List<Integer>> adj, boolean[] visited, boolean[] recStack, int source){
        visited[source] = true;
        recStack[source] = true;
        for(int neighbor : adj.get(source)){
            if(!visited[neighbor]){
                if(dfsRec(adj,visited,recStack,neighbor)) {
                    return true;
                }
            }else if(recStack[neighbor]){return true;}
        }
        recStack[source] = false;
        return false;
    }
}
