package graphs;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

public class BFS {
    public static void main(String[] args) {

    }
    public static void bfsForDisconnectedGraph(List<List<Integer>> adj){
        boolean[] visited = new boolean[adj.size()];
        int connectedComponents = 0;
        for(int i = 0; i < visited.length; i++){
            if(!visited[i]){
                bfs(adj,i,visited);
                connectedComponents++;
            }
        }
        System.out.println(connectedComponents);
    }
    public static void bfs(List<List<Integer>> adj, int s, boolean[] visited){
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(s);
        visited[s] = true;
        while(!q.isEmpty()){
            int u = q.poll();
            System.out.print(u+" ");
            for(int neighbor : adj.get(u)){
                if(!visited[neighbor]) {
                    visited[neighbor] = true;
                    q.offer(neighbor);
                }
            }
        }
        System.out.println();
    }
    public static int[] shortestPathUnWeightedGraph(List<List<Integer>> adj, int s){
        int[] dist = new int[adj.size()];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[s] = 0;
        Queue<Integer> q = new ArrayDeque<>();
        boolean[] visited = new boolean[adj.size()];
        q.offer(s);
        visited[s] = true;
        while(!q.isEmpty()){
            int u = q.poll();
            for(int neighbor : adj.get(u)){
                if(!visited[neighbor]){
                    dist[neighbor] = dist[u] + 1;
                    visited[neighbor] = true;
                    q.offer(neighbor);
                }
            }
        }
        return dist;
    }
}
