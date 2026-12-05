package graphs;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Queue;

public class TopologicalSorting {

    public void dfs(List<List<Integer>> adj){
        Deque<Integer> stack = new ArrayDeque<>();
        boolean[] visited = new boolean[adj.size()];
        for(int i = 0; i < visited.length; i++){
            if(!visited[i]){
                dfs(adj,stack,i,visited);
            }
        }
        while(!stack.isEmpty()){
            System.out.print(stack.pop()+" ");
        }
    }

    public void dfs(List<List<Integer>> adj, Deque<Integer> stack, int source, boolean[] visited){
        visited[source] = true;
        for(int neighbor : adj.get(source)){
            if(!visited[neighbor]){
                dfs(adj,stack,neighbor,visited);
            }
        }
        stack.push(source);
    }

    public void khansAlgorithmBFS(List<List<Integer>> adj){
        int[] indegree = buildInDegree(adj);
        Queue<Integer> q = new ArrayDeque<>();
        for(int i = 0; i < indegree.length; i++){
            if(indegree[i] == 0){
                q.offer(i);
            }
        }
        while(!q.isEmpty()){
            int node = q.poll();
            System.out.println(node+" ");
            for(int neighbor : adj.get(node)){
                indegree[neighbor]--;
                if(indegree[neighbor] == 0){
                    q.offer(neighbor);
                }
            }
        }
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
}
